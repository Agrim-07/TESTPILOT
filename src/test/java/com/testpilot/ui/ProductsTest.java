package com.testpilot.ui;

import static org.testng.Assert.assertEquals;

import com.testpilot.pages.SortOption;
import io.qameta.allure.Feature;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import org.testng.annotations.Test;

@Feature("Products")
public class ProductsTest extends BaseUiTest {

    @Test(groups = "regression", description = "Inventory lists six products")
    public void inventoryShowsSixProducts() {
        assertEquals(loginAsStandardUser().productNames().size(), 6);
    }

    @Test(groups = "regression", dataProvider = "nameSorts", dataProviderClass = UiDataProviders.class)
    public void productsCanBeSortedByName(SortOption option, Comparator<String> order) {
        List<String> actual = loginAsStandardUser().sortBy(option).productNames();
        assertEquals(actual, actual.stream().sorted(order).toList(), "Names not sorted for " + option);
    }

    @Test(groups = "regression", dataProvider = "priceSorts", dataProviderClass = UiDataProviders.class)
    public void productsCanBeSortedByPrice(SortOption option, Comparator<BigDecimal> order) {
        List<BigDecimal> actual = loginAsStandardUser().sortBy(option).productPrices();
        assertEquals(actual, actual.stream().sorted(order).toList(), "Prices not sorted for " + option);
    }
}
