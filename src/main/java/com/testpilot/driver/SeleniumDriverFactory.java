package com.testpilot.driver;

import com.testpilot.config.Browser;
import com.testpilot.config.TestConfig;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/** Creates local browsers. Selenium Manager (bundled with Selenium 4) downloads matching drivers. */
public final class SeleniumDriverFactory implements DriverFactory {
    private static final Logger log = LogManager.getLogger(SeleniumDriverFactory.class);

    // SauceDemo's demo password triggers Chromium's "password breach" popup, which blocks clicks.
    private static final Map<String, Object> NO_PASSWORD_PROMPTS = Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false,
            "profile.password_manager_leak_detection", false);

    private final Browser browser;
    private final boolean headless;

    public SeleniumDriverFactory(TestConfig config) {
        this.browser = config.browser();
        this.headless = config.headless();
    }

    @Override
    public WebDriver create() {
        log.info("Starting {} (headless={})", browser, headless);
        WebDriver driver = switch (browser) {
            case EDGE -> new EdgeDriver(chromiumSettings(new EdgeOptions()));
            case CHROME -> new ChromeDriver(chromiumSettings(new ChromeOptions()));
            case FIREFOX -> new FirefoxDriver(firefoxOptions());
        };
        driver.manage().window().setSize(new Dimension(1920, 1080));
        return driver;
    }

    private <T extends ChromiumOptions<T>> T chromiumSettings(T options) {
        options.setExperimentalOption("prefs", NO_PASSWORD_PROMPTS);
        if (headless) {
            options.addArguments("--headless=new", "--disable-dev-shm-usage");
        }
        return options;
    }

    private FirefoxOptions firefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless");
        }
        return options;
    }
}
