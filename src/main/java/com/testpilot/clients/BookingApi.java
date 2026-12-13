package com.testpilot.clients;

import io.restassured.response.Response;
import java.util.Map;

/**
 * Booking operations. Bodies are Objects on purpose: negative tests must be able to send malformed
 * payloads (maps, raw strings) as well as typed Booking records. A null token means "no credentials".
 */
public interface BookingApi {
    Response create(Object body);

    Response get(String id);

    default Response get(int id) {
        return get(String.valueOf(id));
    }

    Response findIds(Map<String, String> filters);

    Response update(int id, Object body, String token);

    Response partialUpdate(int id, Object body, String token);

    Response delete(int id, String token);
}
