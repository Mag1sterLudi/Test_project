package ru.master.automation.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikipediaSearchPage extends BaseMobilePage {
    private static final By SEARCH_INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");

    public WikipediaSearchPage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public WikipediaSearchPage searchFor(String query) {
        visible(SEARCH_INPUT).sendKeys(query);
        return this;
    }

    public WikipediaArticlePage openResult(String title) {
        WebElement result = wait.until(driver -> driver
                .findElements(AppiumBy.className("android.widget.TextView"))
                .stream()
                .filter(element -> title.equals(element.getText()) && element.isDisplayed())
                .findFirst()
                .orElse(null));
        result.click();
        return new WikipediaArticlePage(driver, wait);
    }
}
