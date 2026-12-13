package com.testpilot.clients;

import static io.restassured.RestAssured.given;

import com.testpilot.models.AuthRequest;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;
import java.util.Objects;

/** One backend, three small interfaces: callers depend only on the capability they use (ISP/DIP). */
public final class RestfulBookerClient implements HealthApi, AuthApi, BookingApi {
    private final RequestSpecification spec;

    public RestfulBookerClient(RequestSpecification spec) {
        this.spec = Objects.requireNonNull(spec, "spec");
    }

    @Override
    public Response ping() {
        return given().spec(spec).when().get("/ping");
    }

    @Override
    public Response createToken(String username, String password) {
        return given().spec(spec).body(new AuthRequest(username, password)).when().post("/auth");
    }

    @Override
    public Response create(Object body) {
        return given().spec(spec).body(body).when().post("/booking");
    }

    @Override
    public Response get(String id) {
        return given().spec(spec).when().get("/booking/{id}", id);
    }

    @Override
    public Response findIds(Map<String, String> filters) {
        return given().spec(spec).queryParams(filters).when().get("/booking");
    }

    @Override
    public Response update(int id, Object body, String token) {
        return authenticated(token).body(body).when().put("/booking/{id}", id);
    }

    @Override
    public Response partialUpdate(int id, Object body, String token) {
        return authenticated(token).body(body).when().patch("/booking/{id}", id);
    }

    @Override
    public Response delete(int id, String token) {
        return authenticated(token).when().delete("/booking/{id}", id);
    }

    private RequestSpecification authenticated(String token) {
        RequestSpecification request = given().spec(spec);
        return token == null ? request : request.cookie("token", token);
    }
}
