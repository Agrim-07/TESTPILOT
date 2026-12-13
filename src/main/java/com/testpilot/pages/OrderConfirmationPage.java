package com.testpilot.pages;

import com.testpilot.core.UiActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public final class OrderConfirmationPage {
    private static final By HEADER = By.className("complete-header");
    private static final By BACK_HOME = By.cssSelector("[data-test='back-to-products']");

    private final UiActions ui;

    public OrderConfirmationPage(UiActions ui) {
        this.ui = ui;
    }

    public String header() {
        return ui.textOf(HEADER);
    }

    @Step("Back to products")
    public ProductsPage backToProducts() {
        ui.click(BACK_HOME);
        return new ProductsPage(ui);
    }
}
