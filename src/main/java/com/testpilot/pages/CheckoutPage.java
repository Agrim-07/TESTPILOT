package com.testpilot.pages;

import com.testpilot.core.UiActions;
import com.testpilot.models.CheckoutInfo;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

/** Checkout step one: customer information. */
public final class CheckoutPage {
    private static final By FIRST_NAME = By.cssSelector("[data-test='firstName']");
    private static final By LAST_NAME = By.cssSelector("[data-test='lastName']");
    private static final By POSTAL_CODE = By.cssSelector("[data-test='postalCode']");
    private static final By CONTINUE = By.cssSelector("[data-test='continue']");
    private static final By ERROR = By.cssSelector("[data-test='error']");

    private final UiActions ui;

    public CheckoutPage(UiActions ui) {
        this.ui = ui;
    }

    @Step("Submit checkout information")
    public CheckoutOverviewPage submitInformation(CheckoutInfo info) {
        fillAndContinue(info);
        return new CheckoutOverviewPage(ui);
    }

    @Step("Submit checkout information (expecting a validation error)")
    public CheckoutPage submitInformationExpectingError(CheckoutInfo info) {
        fillAndContinue(info);
        return this;
    }

    public String errorMessage() {
        return ui.textOf(ERROR);
    }

    private void fillAndContinue(CheckoutInfo info) {
        ui.type(FIRST_NAME, info.firstName());
        ui.type(LAST_NAME, info.lastName());
        ui.type(POSTAL_CODE, info.postalCode());
        ui.click(CONTINUE);
    }
}
