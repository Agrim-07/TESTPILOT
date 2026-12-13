package com.testpilot.driver;

import org.openqa.selenium.WebDriver;

/** Abstraction over "how a browser is created" so DriverManager does not depend on Selenium vendors. */
public interface DriverFactory {
    WebDriver create();
}
