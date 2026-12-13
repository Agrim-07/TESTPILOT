package com.testpilot.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** RESTful Booker booking. Component names match the API's lower-case JSON field names. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Booking(String firstname, String lastname, int totalprice, boolean depositpaid,
                      BookingDates bookingdates, String additionalneeds) { }
