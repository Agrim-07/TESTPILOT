package com.testpilot.pages;

import com.testpilot.core.UiActions;
import io.qameta.allure.Step;
import java.math.BigDecimal;
import java.util.List;
import org.openqa.selenium.By;

public final class ProductsPage {
    private static final By TITLE = By.className("title");
    private static final By INVENTORY_LIST = By.className("inventory_list");
    private static final By ITEM_NAME = By.className("inventory_item_name");
    private static final By ITEM_PRICE = By.className("inventory_item_price");
    private static final By SORT = By.cssSelector("[data-test='product-sort-container']");
    private static final By CART_LINK = By.className("shopping_cart_link");
    private static final By CART_BADGE = By.className("shopping_cart_badge");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = By.id("logout_sidebar_link");

    private final UiActions ui;

    public ProductsPage(UiActions ui) {
        this.ui = ui;
    }

    public String title() {
        return ui.textOf(TITLE);
    }

    public List<String> productNames() {
        ui.visible(INVENTORY_LIST);
        return ui.texts(ITEM_NAME);
    }

    public List<BigDecimal> productPrices() {
        ui.visible(INVENTORY_LIST);
        return ui.texts(ITEM_PRICE).stream().map(SauceDemoText::money).toList();
    }

    @Step("Sort products by {option}")
    public ProductsPage sortBy(SortOption option) {
        ui.dropdown(SORT).selectByValue(option.value());
        return this;
    }

    @Step("Add '{productName}' to cart")
    public ProductsPage addToCart(String productName) {
        ui.click(button("add-to-cart-", productName));
        ui.visible(button("remove-", productName)); // button flips once the cart state has updated
        return this;
    }

    @Step("Remove '{productName}' from cart")
    public ProductsPage removeFromCart(String productName) {
        ui.click(button("remove-", productName));
        ui.visible(button("add-to-cart-", productName));
        return this;
    }

    public int cartCount() {
        return ui.isPresent(CART_BADGE) ? Integer.parseInt(ui.textOf(CART_BADGE)) : 0;
    }

    @Step("Open the cart")
    public CartPage openCart() {
        ui.click(CART_LINK);
        return new CartPage(ui);
    }

    @Step("Log out via the side menu")
    public LoginPage logout() {
        ui.click(MENU_BUTTON);
        ui.click(LOGOUT_LINK);
        return new LoginPage(ui);
    }

    private static By button(String prefix, String productName) {
        return By.cssSelector("[data-test='" + prefix + SauceDemoText.slug(productName) + "']");
    }
}
