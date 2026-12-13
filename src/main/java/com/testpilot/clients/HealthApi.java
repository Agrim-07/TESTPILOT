package com.testpilot.clients;

import io.restassured.response.Response;

public interface HealthApi {
    Response ping();
}
