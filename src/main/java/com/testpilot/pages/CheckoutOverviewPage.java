package com.testpilot.pages;

import com.testpilot.core.UiActions;
import io.qameta.allure.Step;
import java.math.BigDecimal;
import java.util.List;
import org.openqa.selenium.By;

/** Checkout step two: order summary. */
public final class CheckoutOverviewPage {
    private static final By ITEM_NAME = By.className("inventory_item_name");
    private static final By ITEM_TOTAL = By.className("summary_subtotal_label");
    private static final By TAX = By.className("summary_tax_label");
    private static final By TOTAL = By.className("summary_total_label");
    private static final By FINISH = By.cssSelector("[data-test='finish']");

    private final UiActions ui;

    public CheckoutOverviewPage(UiActions ui) {
        this.ui = ui;
    }

    public List<String> itemNames() {
        ui.visible(TOTAL);
        return ui.texts(ITEM_NAME);
    }

    public BigDecimal itemTotal() { return SauceDemoText.money(ui.textOf(ITEM_TOTAL)); }

    public BigDecimal tax() { return SauceDemoText.money(ui.textOf(TAX)); }

    public BigDecimal total() { return SauceDemoText.money(ui.textOf(TOTAL)); }

    @Step("Finish the order")
    public OrderConfirmationPage finish() {
        ui.click(FINISH);
        return new OrderConfirmationPage(ui);
    }
}
