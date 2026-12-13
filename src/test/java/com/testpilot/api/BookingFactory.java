package com.testpilot.api;

import com.testpilot.models.Booking;
import com.testpilot.models.BookingDates;
import java.util.UUID;

/** Test-data builders. Immutable records are copied, never mutated. */
final class BookingFactory {
    private BookingFactory() { }

    static Booking standard() {
        return new Booking("Jim", "Brown", 111, true, new BookingDates("2027-01-01", "2027-01-05"), "Breakfast");
    }

    static Booking withFirstname(String firstname) {
        Booking base = standard();
        return new Booking(firstname, base.lastname(), base.totalprice(), base.depositpaid(),
                base.bookingdates(), base.additionalneeds());
    }

    static String uniqueFirstname() {
        return "Pilot" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);
    }
}
