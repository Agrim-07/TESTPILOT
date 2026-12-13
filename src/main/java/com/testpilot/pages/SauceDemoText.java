package com.testpilot.pages;

import java.math.BigDecimal;
import java.util.Locale;

/** Pure text helpers shared by SauceDemo page objects. */
final class SauceDemoText {
    private SauceDemoText() { }

    /** "Sauce Labs Backpack" -> "sauce-labs-backpack" (the suffix SauceDemo uses in data-test ids). */
    static String slug(String productName) {
        return productName.toLowerCase(Locale.ROOT).replace(' ', '-');
    }

    /** "Item total: $29.99" or "$29.99" -> 29.99 (BigDecimal avoids floating-point money errors). */
    static BigDecimal money(String text) {
        return new BigDecimal(text.substring(text.indexOf('$') + 1).trim());
    }
}
