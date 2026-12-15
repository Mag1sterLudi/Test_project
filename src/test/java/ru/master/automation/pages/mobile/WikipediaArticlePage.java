package ru.master.automation.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikipediaArticlePage extends BaseMobilePage {
    public WikipediaArticlePage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean hasTitle(String title) {
        closeYearInReview();
        return visible(AppiumBy.xpath("//android.widget.TextView[@text='" + title + "']"))
                .isDisplayed();
    }

    // Как показала практика, на экране статьи
    // UiScrollable работает стабильнее жестов scrollGesture.
    @SuppressWarnings("deprecation")
    public boolean scrollToSection(String section) {
        closeYearInReview();
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".setMaxSearchSwipes(20)"
                + ".scrollIntoView(new UiSelector().text(\"" + section + "\"))";
        return wait.until(driver -> driver.findElement(
                AppiumBy.androidUIAutomator(selector)).isDisplayed());
    }
}
