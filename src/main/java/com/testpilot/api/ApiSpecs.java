package com.testpilot.api;

import com.testpilot.config.TestConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/** Builds the shared request specification: base URI, JSON headers, Allure evidence, call logging. */
public final class ApiSpecs {
    private ApiSpecs() { }

    public static RequestSpecification baseRequest(TestConfig config) {
        return new RequestSpecBuilder()
                .setBaseUri(config.apiBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept("application/json") // exact value: RestAssured's ContentType.JSON sends a list that the demo server rejects with 418
                .addFilter(new AllureRestAssured())
                .addFilter(new CallLoggingFilter())
                .build();
    }
}
