package com.testpilot.api;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import com.testpilot.models.AuthResponse;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Feature("Health and authentication")
public class AuthApiTest extends BaseApiTest {

    @Test(groups = "smoke", description = "Health check answers 201 Created")
    public void pingReturnsCreated() {
        Response response = health.ping();
        assertEquals(response.statusCode(), 201);
        assertEquals(response.asString(), "Created");
        assertTrue(response.time() < 15_000, "Ping took " + response.time() + " ms");
    }

    @Test(groups = "smoke", description = "Valid credentials return a token")
    public void validCredentialsReturnToken() {
        Response response = auth.createToken(config.apiUsername(), config.apiPassword());
        assertEquals(response.statusCode(), 200);
        assertTrue(response.contentType().contains("application/json"), response.contentType());
        String token = response.as(AuthResponse.class).token();
        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @DataProvider(name = "badCredentials")
    public Object[][] badCredentials() {
        return new Object[][] {{"admin", "wrong"}, {"nobody", "password123"}, {"", ""}};
    }

    @Test(groups = "regression", dataProvider = "badCredentials",
            description = "Invalid credentials never yield a token")
    public void invalidCredentialsDoNotReturnToken(String username, String password) {
        Response response = auth.createToken(username, password);
        // The service is documented to report failure in the body; record the status without assuming it.
        Allure.step("HTTP status for bad credentials: " + response.statusCode());
        AuthResponse body = response.as(AuthResponse.class);
        assertNull(body.token(), "Token must not be issued");
        assertEquals(body.reason(), "Bad credentials");
    }
}
