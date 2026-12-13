package com.testpilot.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import com.testpilot.models.Booking;
import com.testpilot.models.BookingDates;
import com.testpilot.models.BookingResponse;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;

@Feature("Booking CRUD")
public class BookingCrudTest extends BaseApiTest {

    @Test(groups = "smoke", description = "POST /booking stores and echoes the booking")
    public void createBookingEchoesPayload() {
        Booking sent = BookingFactory.standard();
        Response response = bookings.create(sent);
        assertEquals(response.statusCode(), 200);
        response.then().body(matchesJsonSchemaInClasspath("schemas/booking-created.json"));
        BookingResponse created = response.as(BookingResponse.class);
        assertTrue(created.bookingid() > 0);
        assertEquals(created.booking(), sent);
        bookings.delete(created.bookingid(), adminToken());
    }

    @Test(groups = "smoke", description = "GET /booking/{id} returns the stored booking as JSON")
    public void getBookingReturnsStoredBooking() {
        Booking sent = BookingFactory.standard();
        int id = createBooking(sent);
        Response response = bookings.get(id);
        assertEquals(response.statusCode(), 200);
        assertTrue(response.contentType().contains("application/json"), response.contentType());
        response.then().body(matchesJsonSchemaInClasspath("schemas/booking.json"));
        assertEquals(response.as(Booking.class), sent);
    }

    @Test(groups = "regression", description = "GET /booking lists ids")
    public void bookingListIsNotEmpty() {
        createBooking(BookingFactory.standard());
        Response response = bookings.findIds(Map.of());
        assertEquals(response.statusCode(), 200);
        assertFalse(response.jsonPath().getList("bookingid").isEmpty());
    }

    @Test(groups = "regression", description = "firstname filter finds a freshly created booking")
    public void bookingCanBeFoundByFirstname() {
        String firstname = BookingFactory.uniqueFirstname();
        int id = createBooking(BookingFactory.withFirstname(firstname));
        Response response = bookings.findIds(Map.of("firstname", firstname));
        assertEquals(response.statusCode(), 200);
        assertTrue(response.jsonPath().getList("bookingid", Integer.class).contains(id));
    }

    @Test(groups = "smoke", description = "PUT replaces every field")
    public void updateReplacesBooking() {
        int id = createBooking(BookingFactory.standard());
        Booking replacement = new Booking("Anna", "Smith", 222, false,
                new BookingDates("2027-02-01", "2027-02-03"), "Late checkout");
        Response response = bookings.update(id, replacement, adminToken());
        assertEquals(response.statusCode(), 200);
        assertEquals(response.as(Booking.class), replacement);
        assertEquals(bookings.get(id).as(Booking.class), replacement);
    }

    @Test(groups = "regression", description = "PATCH changes only the supplied fields")
    public void partialUpdateKeepsOtherFields() {
        Booking original = BookingFactory.standard();
        int id = createBooking(original);
        Response response = bookings.partialUpdate(id, Map.of("firstname", "Patched", "totalprice", 999), adminToken());
        assertEquals(response.statusCode(), 200);
        Booking after = response.as(Booking.class);
        assertEquals(after.firstname(), "Patched");
        assertEquals(after.totalprice(), 999);
        assertEquals(after.lastname(), original.lastname());
        assertEquals(after.bookingdates(), original.bookingdates());
        assertEquals(after.additionalneeds(), original.additionalneeds());
    }

    @Test(groups = "smoke", description = "DELETE removes the booking")
    public void deletedBookingIsGone() {
        int id = createBooking(BookingFactory.standard());
        assertEquals(bookings.delete(id, adminToken()).statusCode(), 201);
        assertEquals(bookings.get(id).statusCode(), 404);
    }

    @Test(groups = "regression", description = "Unknown filter results are an empty list, not an error")
    public void unknownFirstnameFilterReturnsEmptyList() {
        Response response = bookings.findIds(Map.of("firstname", BookingFactory.uniqueFirstname()));
        assertEquals(response.statusCode(), 200);
        List<Integer> ids = response.jsonPath().getList("bookingid", Integer.class);
        assertTrue(ids.isEmpty(), "Unexpected matches: " + ids);
    }
}
