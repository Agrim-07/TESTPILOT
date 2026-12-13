package com.testpilot.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;

/**
 * Immutable framework configuration.
 * Precedence (highest first): JVM system property, environment variable, default.properties.
 */
public final class TestConfig {
    private static final String DEFAULTS_RESOURCE = "config/default.properties";

    private final Properties properties;

    private TestConfig(Properties properties) {
        this.properties = properties;
    }

    public static TestConfig load() {
        Properties defaults = readDefaults();
        Properties merged = new Properties();
        for (String key : defaults.stringPropertyNames()) {
            merged.setProperty(key, override(key).orElse(defaults.getProperty(key)));
        }
        return new TestConfig(merged);
    }

    /** Builds a config from explicit values (used by unit tests and for dependency injection). */
    public static TestConfig of(Properties values) {
        Objects.requireNonNull(values, "values");
        Properties copy = new Properties();
        copy.putAll(values);
        return new TestConfig(copy);
    }

    public Browser browser()        { return Browser.fromString(required("testpilot.browser")); }
    public boolean headless()       { return Boolean.parseBoolean(required("testpilot.headless")); }
    public String uiBaseUrl()       { return required("testpilot.ui.base-url"); }
    public Duration explicitWait()  { return Duration.ofSeconds(requiredInt("testpilot.ui.wait-seconds")); }
    public String uiUsername()      { return required("testpilot.ui.username"); }
    public String uiPassword()      { return required("testpilot.ui.password"); }
    public String apiBaseUrl()      { return required("testpilot.api.base-url"); }
    public String apiUsername()     { return required("testpilot.api.username"); }
    public String apiPassword()     { return required("testpilot.api.password"); }

    private String required(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new ConfigurationException("Missing required configuration key: " + key);
        }
        return value.trim();
    }

    private int requiredInt(String key) {
        String value = required(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new ConfigurationException("Key " + key + " must be an integer but was '" + value + "'", e);
        }
    }

    private static Optional<String> override(String key) {
        String fromSystem = System.getProperty(key);
        if (fromSystem != null && !fromSystem.isBlank()) {
            return Optional.of(fromSystem);
        }
        String envName = key.toUpperCase(Locale.ROOT).replaceAll("[^A-Z0-9]", "_");
        return Optional.ofNullable(System.getenv(envName)).filter(v -> !v.isBlank());
    }

    private static Properties readDefaults() {
        try (InputStream in = TestConfig.class.getClassLoader().getResourceAsStream(DEFAULTS_RESOURCE)) {
            if (in == null) {
                throw new ConfigurationException("Missing classpath resource: " + DEFAULTS_RESOURCE);
            }
            Properties defaults = new Properties();
            defaults.load(in);
            return defaults;
        } catch (IOException e) {
            throw new ConfigurationException("Cannot read " + DEFAULTS_RESOURCE, e);
        }
    }
}
