package com.testpilot.config;

import java.util.Arrays;
import java.util.Locale;

public enum Browser {
    EDGE, CHROME, FIREFOX;

    public static Browser fromString(String value) {
        try {
            return valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new ConfigurationException(
                    "Unsupported browser '" + value + "'. Supported: " + Arrays.toString(values()), e);
        }
    }
}
