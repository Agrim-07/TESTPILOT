package com.testpilot.ui;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.testpilot.pages.CartPage;
import com.testpilot.pages.ProductsPage;
import io.qameta.allure.Feature;
import java.util.List;
import org.testng.annotations.Test;

@Feature("Cart")
public class CartTest extends BaseUiTest {
    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    @Test(groups = "smoke", description = "Added product appears in the cart badge and cart page")
    public void addedProductAppearsInCart() {
        ProductsPage products = loginAsStandardUser().addToCart(BACKPACK);
        assertEquals(products.cartCount(), 1);
        assertEquals(products.openCart().itemNames(), List.of(BACKPACK));
    }

    @Test(groups = "regression", description = "Badge counts multiple products and drops on removal")
    public void badgeTracksAddAndRemove() {
        ProductsPage products = loginAsStandardUser().addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        assertEquals(products.cartCount(), 2);
        assertEquals(products.removeFromCart(BACKPACK).cartCount(), 1);
    }

    @Test(groups = "regression", description = "Removing the only item on the cart page empties the cart")
    public void removingItemInCartEmptiesCart() {
        CartPage cart = loginAsStandardUser().addToCart(BACKPACK).openCart().removeItem(BACKPACK);
        assertTrue(cart.itemNames().isEmpty());
    }
}
