package ru.master.automation.tests.web;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.master.automation.config.TestConfig;
import ru.master.automation.utils.DriverFactory;

import java.time.Duration;

public abstract class BaseWebTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(TestConfig.pageLoadTimeoutSeconds()));
        driver.manage().window().setSize(new Dimension(1440, 900));
        wait = new WebDriverWait(driver,
                Duration.ofSeconds(TestConfig.waitTimeoutSeconds()));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
