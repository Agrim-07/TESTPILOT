package com.testpilot.ui;

import com.testpilot.config.TestConfig;
import com.testpilot.core.UiActions;
import com.testpilot.driver.DriverManager;
import com.testpilot.driver.SeleniumDriverFactory;
import com.testpilot.driver.WebDriverProvider;
import com.testpilot.pages.LoginPage;
import com.testpilot.pages.ProductsPage;
import java.util.Optional;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Browser lifecycle for UI tests. TestNG shares one instance of a test class across threads in
 * parallel="methods" mode, so this class keeps NO per-test mutable fields: the driver lives in
 * DriverManager's ThreadLocal and page objects are created on demand.
 */
public abstract class BaseUiTest implements WebDriverProvider {
    protected final TestConfig config = TestConfig.load();
    private final DriverManager drivers = new DriverManager(new SeleniumDriverFactory(config));

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        drivers.start();
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser() {
        drivers.quit();
    }

    @Override
    public Optional<WebDriver> activeDriver() {
        return drivers.find();
    }

    protected UiActions ui() {
        return new UiActions(drivers.get(), config.explicitWait());
    }

    protected LoginPage openLoginPage() {
        return new LoginPage(ui()).open(config.uiBaseUrl());
    }

    protected ProductsPage loginAsStandardUser() {
        return openLoginPage().loginAs(config.uiUsername(), config.uiPassword());
    }
}
