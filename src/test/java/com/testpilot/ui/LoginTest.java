package com.testpilot.ui;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.testpilot.models.LoginCase;
import com.testpilot.pages.LoginPage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Feature("Login")
public class LoginTest extends BaseUiTest {

    @Test(groups = "smoke", description = "Standard user can log in and sees the product list")
    public void validUserCanLogIn() {
        assertEquals(loginAsStandardUser().title(), "Products");
    }

    @Test(groups = "regression", dataProvider = "invalidLogins", dataProviderClass = UiDataProviders.class,
            description = "Invalid or blocked credentials show an error and do not log in")
    public void invalidLoginShowsError(LoginCase loginCase) {
        LoginPage page = openLoginPage().loginExpectingError(loginCase.username(), loginCase.password());
        assertTrue(page.errorMessage().contains(loginCase.expectedError()),
                "Unexpected error for case '" + loginCase.caseName() + "': " + page.errorMessage());
    }

    @Test(groups = "regression", description = "Logging out returns to the login form")
    public void logoutReturnsToLoginPage() {
        assertTrue(loginAsStandardUser().logout().isLoginFormVisible());
    }

    @Test(groups = "regression", description = "Protected page is not reachable without logging in")
    public void inventoryIsProtectedWhenLoggedOut() {
        LoginPage page = new LoginPage(ui()).openInventoryDirectly(config.uiBaseUrl());
        assertTrue(page.errorMessage().contains("when you are logged in"), page.errorMessage());
    }
}
