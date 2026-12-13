package com.testpilot.pages;

import com.testpilot.core.UiActions;
import io.qameta.allure.Step;
import java.util.List;
import org.openqa.selenium.By;

public final class CartPage {
    private static final By TITLE = By.className("title");
    private static final By ITEM_NAME = By.className("inventory_item_name");
    private static final By CHECKOUT = By.cssSelector("[data-test='checkout']");
    private static final By CONTINUE_SHOPPING = By.cssSelector("[data-test='continue-shopping']");

    private final UiActions ui;

    public CartPage(UiActions ui) {
        this.ui = ui;
    }

    public List<String> itemNames() {
        ui.visible(TITLE);
        return ui.texts(ITEM_NAME);
    }

    @Step("Remove '{productName}' from the cart page")
    public CartPage removeItem(String productName) {
        By removeButton = By.cssSelector("[data-test='remove-" + SauceDemoText.slug(productName) + "']");
        ui.click(removeButton);
        ui.waitUntilGone(removeButton);
        return this;
    }

    @Step("Continue shopping")
    public ProductsPage continueShopping() {
        ui.click(CONTINUE_SHOPPING);
        return new ProductsPage(ui);
    }

    @Step("Proceed to checkout")
    public CheckoutPage checkout() {
        ui.click(CHECKOUT);
        return new CheckoutPage(ui);
    }
}
