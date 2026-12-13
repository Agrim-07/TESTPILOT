package com.testpilot.ui;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.testpilot.models.CheckoutInfo;
import com.testpilot.pages.CheckoutOverviewPage;
import com.testpilot.pages.CheckoutPage;
import com.testpilot.pages.ProductsPage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Feature("Checkout")
public class CheckoutTest extends BaseUiTest {
    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    private static final CheckoutInfo VALID_INFO = new CheckoutInfo("Test", "User", "12345");

    @Test(groups = "smoke", description = "End-to-end purchase completes with a confirmation")
    public void userCanCompleteAnOrder() {
        String header = loginAsStandardUser().addToCart(BACKPACK).openCart()
                .checkout().submitInformation(VALID_INFO).finish().header();
        assertEquals(header, "Thank you for your order!");
    }

    @Test(groups = "regression", description = "Overview total equals item total plus tax")
    public void overviewTotalIsItemTotalPlusTax() {
        CheckoutOverviewPage overview = loginAsStandardUser().addToCart(BACKPACK).addToCart(BIKE_LIGHT)
                .openCart().checkout().submitInformation(VALID_INFO);
        assertEquals(overview.itemTotal().add(overview.tax()).compareTo(overview.total()), 0);
    }

    @Test(groups = "regression", dataProvider = "incompleteCheckoutInfo", dataProviderClass = UiDataProviders.class,
            description = "Each required checkout field is validated")
    public void missingCheckoutFieldShowsError(CheckoutInfo info, String expectedError) {
        CheckoutPage page = loginAsStandardUser().addToCart(BACKPACK).openCart()
                .checkout().submitInformationExpectingError(info);
        assertTrue(page.errorMessage().contains(expectedError), page.errorMessage());
    }

    @Test(groups = "regression", description = "After ordering, the user can return to products with an empty cart")
    public void cartIsEmptyAfterOrder() {
        ProductsPage products = loginAsStandardUser().addToCart(BACKPACK).openCart()
                .checkout().submitInformation(VALID_INFO).finish().backToProducts();
        assertEquals(products.cartCount(), 0);
    }
}
