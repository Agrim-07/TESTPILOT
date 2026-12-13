package com.testpilot.driver;

import java.util.Objects;
import java.util.Optional;
import org.openqa.selenium.WebDriver;

/**
 * Owns the WebDriver lifecycle. One WebDriver per thread (ThreadLocal) makes parallel TestNG
 * execution safe even though TestNG shares one test-class instance across threads.
 */
public final class DriverManager {
    private final DriverFactory factory;
    private final ThreadLocal<WebDriver> current = new ThreadLocal<>();

    public DriverManager(DriverFactory factory) {
        this.factory = Objects.requireNonNull(factory, "factory");
    }

    public WebDriver start() {
        WebDriver driver = factory.create();
        current.set(driver);
        return driver;
    }

    public WebDriver get() {
        return find().orElseThrow(() -> new IllegalStateException("No browser started on this thread"));
    }

    public Optional<WebDriver> find() {
        return Optional.ofNullable(current.get());
    }

    public void quit() {
        try {
            find().ifPresent(WebDriver::quit);
        } finally {
            current.remove();
        }
    }
}
