package ru.master.automation.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import ru.master.automation.config.TestConfig;

import java.util.Locale;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        String browser = TestConfig.browser().toLowerCase(Locale.ROOT);

        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                options.addArguments("--headless=new", "--window-size=1440,900");
                return new ChromeDriver(options);
            case "safari":
                return new SafariDriver();
            default:
                throw new IllegalArgumentException("Поддерживаются только браузеры safari и chrome");
        }
    }
}
