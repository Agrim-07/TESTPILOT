package com.testpilot.ui;

import com.testpilot.models.CheckoutInfo;
import com.testpilot.models.LoginCase;
import com.testpilot.pages.SortOption;
import com.testpilot.utilities.TestDataLoader;
import java.math.BigDecimal;
import java.util.Comparator;
import org.testng.annotations.DataProvider;

public final class UiDataProviders {
    private UiDataProviders() { }

    @DataProvider(name = "invalidLogins")
    public static Object[][] invalidLogins() {
        return new TestDataLoader().readList("testdata/login-invalid.json", LoginCase.class).stream()
                .map(loginCase -> new Object[] {loginCase})
                .toArray(Object[][]::new);
    }

    @DataProvider(name = "nameSorts")
    public static Object[][] nameSorts() {
        return new Object[][] {
            {SortOption.NAME_ASC, Comparator.<String>naturalOrder()},
            {SortOption.NAME_DESC, Comparator.<String>reverseOrder()}
        };
    }

    @DataProvider(name = "priceSorts")
    public static Object[][] priceSorts() {
        return new Object[][] {
            {SortOption.PRICE_ASC, Comparator.<BigDecimal>naturalOrder()},
            {SortOption.PRICE_DESC, Comparator.<BigDecimal>reverseOrder()}
        };
    }

    @DataProvider(name = "incompleteCheckoutInfo")
    public static Object[][] incompleteCheckoutInfo() {
        return new Object[][] {
            {new CheckoutInfo("", "User", "12345"), "First Name is required"},
            {new CheckoutInfo("Test", "", "12345"), "Last Name is required"},
            {new CheckoutInfo("Test", "User", ""), "Postal Code is required"}
        };
    }
}
