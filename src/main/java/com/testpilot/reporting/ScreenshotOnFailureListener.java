package com.testpilot.reporting;

import com.testpilot.driver.WebDriverProvider;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Attaches a PNG to the Allure report when a UI test fails. Runs before @AfterMethod quits the browser. */
public class ScreenshotOnFailureListener implements ITestListener {
    private static final Logger log = LogManager.getLogger(ScreenshotOnFailureListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        if (result.getInstance() instanceof WebDriverProvider provider) {
            provider.activeDriver().ifPresent(driver -> attachScreenshot(driver, result.getName()));
        }
    }

    private void attachScreenshot(WebDriver driver, String testName) {
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png", new ByteArrayInputStream(png), ".png");
        } catch (WebDriverException e) {
            log.warn("Could not capture screenshot for {}", testName, e);
        }
    }
}
