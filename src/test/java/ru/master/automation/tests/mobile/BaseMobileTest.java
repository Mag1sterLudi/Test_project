package ru.master.automation.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.master.automation.config.TestConfig;
import ru.master.automation.pages.mobile.WikipediaHomePage;
import ru.master.automation.utils.MobileDriverFactory;

import java.net.MalformedURLException;
import java.time.Duration;

public abstract class BaseMobileTest {
    protected AndroidDriver driver;
    protected WebDriverWait wait;
    protected WikipediaHomePage homePage;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        driver = MobileDriverFactory.createDriver();
        wait = new WebDriverWait(driver,
                Duration.ofSeconds(TestConfig.mobileWaitTimeoutSeconds()));
        homePage = new WikipediaHomePage(driver, wait).open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
