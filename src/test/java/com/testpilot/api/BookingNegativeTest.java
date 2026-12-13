package com.testpilot.api;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Negative scenarios. Where the public demo server's exact error code is a quirk (documented as 500 for
 * bad payloads, 405 for deleting a missing id) the tests accept only the documented codes and log the
 * observed one to Allure. A 418 (wrong Accept header) or any other code therefore fails visibly.
 */
@Feature("Booking negative scenarios")
public class BookingNegativeTest extends BaseApiTest {

    @DataProvider(name = "unknownIds")
    public Object[][] unknownIds() {
        return new Object[][] {{"999999999"}, {"abc"}, {"-1"}};
    }

    @Test(groups = "regression", dataProvider = "unknownIds", description = "Unknown or invalid ids give 404")
    public void getUnknownIdReturnsNotFound(String id) {
        assertEquals(bookings.get(id).statusCode(), 404);
    }

    @Test(groups = "regression", description = "PUT without credentials is forbidden")
    public void updateWithoutTokenIsForbidden() {
        int id = createBooking(BookingFactory.standard());
        assertEquals(bookings.update(id, BookingFactory.standard(), null).statusCode(), 403);
    }

    @Test(groups = "regression", description = "PUT with a bogus token is forbidden")
    public void updateWithInvalidTokenIsForbidden() {
        int id = createBooking(BookingFactory.standard());
        assertEquals(bookings.update(id, BookingFactory.standard(), "not-a-real-token").statusCode(), 403);
    }

    @Test(groups = "regression", description = "PATCH without credentials is forbidden")
    public void partialUpdateWithoutTokenIsForbidden() {
        int id = createBooking(BookingFactory.standard());
        assertEquals(bookings.partialUpdate(id, Map.of("firstname", "X"), null).statusCode(), 403);
    }

    @Test(groups = "regression", description = "DELETE without credentials is forbidden and keeps the booking")
    public void deleteWithoutTokenIsForbidden() {
        int id = createBooking(BookingFactory.standard());
        assertEquals(bookings.delete(id, null).statusCode(), 403);
        assertEquals(bookings.get(id).statusCode(), 200);
    }

    @Test(groups = "regression", description = "Deleting a missing booking is rejected")
    public void deleteUnknownIdIsRejected() {
        Response response = bookings.delete(999_999_999, adminToken());
        Allure.step("HTTP status deleting a missing id: " + response.statusCode());
        assertTrue(List.of(404, 405).contains(response.statusCode()),
                "Expected 404 or 405 but got " + response.statusCode());
    }

    @DataProvider(name = "badPayloads")
    public Object[][] badPayloads() {
        return new Object[][] {
            {"missing fields", Map.of("firstname", "Jim")},
            {"malformed JSON", "{not json"}
        };
    }

    @Test(groups = "regression", dataProvider = "badPayloads", description = "Invalid payloads are not stored")
    public void invalidPayloadIsRejected(String caseName, Object payload) {
        Response response = bookings.create(payload);
        trackIfCreated(response);
        Allure.step("HTTP status for '" + caseName + "': " + response.statusCode());
        assertTrue(List.of(400, 500).contains(response.statusCode()),
                caseName + " returned " + response.statusCode() + " (expected 400 or 500)");
        assertFalse(response.asString().contains("bookingid"), "A booking appears to have been created");
    }

    /**
     * OBSERVED 2026-12-12: the demo server answered 200 for totalprice "abc". This test states the EXPECTED
     * behaviour, so it fails while the defect exists. It lives in the "known-defect" group, which the smoke
     * and regression suites do not run; run it with suites/known-defects.xml.
     */
    @Test(groups = "known-defect", description = "totalprice must be numeric (currently accepted by the server)")
    public void nonNumericTotalPriceIsRejected() {
        Map<String, Object> payload = Map.of("firstname", "Jim", "lastname", "Brown", "totalprice", "abc",
                "depositpaid", true, "bookingdates", Map.of("checkin", "2027-01-01", "checkout", "2027-01-05"));
        Response response = bookings.create(payload);
        trackIfCreated(response);
        Allure.step("HTTP status for non-numeric totalprice: " + response.statusCode());
        assertTrue(List.of(400, 500).contains(response.statusCode()),
                "Server accepted totalprice \"abc\" with status " + response.statusCode() + ": " + response.asString());
    }
}
