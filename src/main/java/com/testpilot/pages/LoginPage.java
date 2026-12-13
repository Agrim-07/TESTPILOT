package com.testpilot.pages;

import com.testpilot.core.UiActions;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
import org.openqa.selenium.By;

public final class LoginPage {
    private static final By USERNAME = By.id("user-name");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR = By.cssSelector("[data-test='error']");

    private final UiActions ui;

    public LoginPage(UiActions ui) {
        this.ui = ui;
    }

    @Step("Open the login page")
    public LoginPage open(String baseUrl) {
        ui.open(baseUrl);
        ui.visible(LOGIN_BUTTON);
        return this;
    }

    @Step("Open /inventory.html without logging in")
    public LoginPage openInventoryDirectly(String baseUrl) {
        ui.open(baseUrl + "/inventory.html");
        ui.visible(LOGIN_BUTTON);
        return this;
    }

    @Step("Log in as {username}")
    public ProductsPage loginAs(String username, @Param(mode = Parameter.Mode.MASKED) String password) {
        submit(username, password);
        return new ProductsPage(ui);
    }

    @Step("Attempt login as {username} (expecting failure)")
    public LoginPage loginExpectingError(String username, @Param(mode = Parameter.Mode.MASKED) String password) {
        submit(username, password);
        return this;
    }

    public String errorMessage() {
        return ui.textOf(ERROR);
    }

    public boolean isLoginFormVisible() {
        return ui.visible(LOGIN_BUTTON).isDisplayed();
    }

    private void submit(String username, String password) {
        ui.type(USERNAME, username);
        ui.type(PASSWORD, password);
        ui.click(LOGIN_BUTTON);
    }
}
