package com.testpilot.api;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;

import com.testpilot.clients.AuthApi;
import com.testpilot.clients.BookingApi;
import com.testpilot.clients.HealthApi;
import com.testpilot.clients.RestfulBookerClient;
import com.testpilot.config.TestConfig;
import com.testpilot.models.AuthResponse;
import com.testpilot.models.Booking;
import com.testpilot.models.BookingResponse;
import io.restassured.response.Response;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;

/** Shared wiring. Created bookings are tracked in a thread-safe queue and removed after the class. */
public abstract class BaseApiTest {
    private static final Logger log = LogManager.getLogger(BaseApiTest.class);

    protected final TestConfig config = TestConfig.load();
    private final RestfulBookerClient backend = new RestfulBookerClient(ApiSpecs.baseRequest(config));
    protected final HealthApi health = backend;
    protected final AuthApi auth = backend;
    protected final BookingApi bookings = backend;

    private final Queue<Integer> createdIds = new ConcurrentLinkedQueue<>();

    protected String adminToken() {
        Response response = auth.createToken(config.apiUsername(), config.apiPassword());
        String token = response.as(AuthResponse.class).token();
        assertNotNull(token, "No token returned: " + response.asString());
        assertFalse(token.isBlank(), "Blank token returned");
        return token;
    }

    protected int createBooking(Booking booking) {
        Response response = bookings.create(booking);
        assertEquals(response.statusCode(), 200, "Booking was not created: " + response.asString());
        int id = response.as(BookingResponse.class).bookingid();
        createdIds.add(id);
        return id;
    }

    /** Registers a booking created by an unexpected 200 so it is deleted after the class. */
    protected void trackIfCreated(Response response) {
        if (response.statusCode() == 200) {
            Integer id = response.jsonPath().get("bookingid");
            if (id != null) {
                createdIds.add(id);
            }
        }
    }

    @AfterClass(alwaysRun = true)
    public void removeCreatedBookings() {
        if (createdIds.isEmpty()) {
            return;
        }
        try {
            String token = adminToken();
            createdIds.forEach(id -> bookings.delete(id, token)); // already-deleted ids simply answer 405
        } catch (RuntimeException | AssertionError e) {
            log.warn("Cleanup of test bookings failed; they remain on the public demo server", e);
        }
    }
}
