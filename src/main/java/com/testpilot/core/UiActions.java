package com.testpilot.core;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Explicit-wait building block shared by page objects (composition, not a BasePage superclass).
 * No implicit waits and no Thread.sleep anywhere in the framework.
 */
public final class UiActions {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public UiActions(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }

    public void open(String url) {
        driver.get(url);
    }

    public WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void type(By locator, String text) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String textOf(By locator) {
        return visible(locator).getText();
    }

    /** Snapshot of texts; callers wait for a page anchor first so an empty list is a real answer. */
    public List<String> texts(By locator) {
        return driver.findElements(locator).stream().map(WebElement::getText).toList();
    }

    public boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    public Select dropdown(By locator) {
        return new Select(visible(locator));
    }

    public void waitUntilGone(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitUntil(Function<WebDriver, Boolean> condition) {
        wait.until(condition);
    }
}
