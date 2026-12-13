package com.testpilot.driver;

import java.util.Optional;
import org.openqa.selenium.WebDriver;

/** Lets reporting code (e.g. the screenshot listener) find a test's driver without knowing the test class. */
public interface WebDriverProvider {
    Optional<WebDriver> activeDriver();
}
