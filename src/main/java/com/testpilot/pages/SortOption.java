package com.testpilot.pages;

/** Sort choices of the products dropdown; value() is the HTML option value. */
public enum SortOption {
    NAME_ASC("az"), NAME_DESC("za"), PRICE_ASC("lohi"), PRICE_DESC("hilo");

    private final String value;

    SortOption(String value) { this.value = value; }

    public String value() { return value; }
}
