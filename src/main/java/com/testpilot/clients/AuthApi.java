package com.testpilot.clients;

import io.restassured.response.Response;

public interface AuthApi {
    Response createToken(String username, String password);
}
