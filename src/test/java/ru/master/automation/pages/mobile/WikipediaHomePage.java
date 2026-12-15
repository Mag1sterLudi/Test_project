package ru.master.automation.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikipediaHomePage extends BaseMobilePage {
    private static final By HOME_TAB = AppiumBy.xpath("//android.widget.TextView[@text='Home']");
    private static final By SEARCH_TAB = AppiumBy.xpath("//android.widget.TextView[@text='Search']");
    private static final By SEARCH_CARD = AppiumBy.id("org.wikipedia:id/search_card");
    private static final By FORWARD_BUTTON = AppiumBy.accessibilityId("Forward");
    private static final By SKIP_BUTTON = AppiumBy.xpath("//android.widget.TextView[@text='Skip']");
    private static final By CLOSE_HINT_BUTTON = AppiumBy.accessibilityId("Close");
    private static final By ARTICLE_SCREEN = AppiumBy.id("org.wikipedia:id/page_fragment");
    private static final By SEARCH_INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");

    public WikipediaHomePage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public WikipediaHomePage open() {
        for (int screen = 0; screen < 3; screen++) {
            closeYearInReview();
            if (!driver.findElements(SEARCH_TAB).isEmpty()
                    || !driver.findElements(FORWARD_BUTTON).isEmpty()) {
                break;
            }
            if (!driver.findElements(ARTICLE_SCREEN).isEmpty()
                    || !driver.findElements(SEARCH_INPUT).isEmpty()) {
                driver.navigate().back();
            } else {
                break;
            }
        }

        for (int screen = 0; screen < 4; screen++) {
            wait.until(driver -> {
                closeYearInReview();
                return !driver.findElements(SEARCH_TAB).isEmpty()
                        || !driver.findElements(FORWARD_BUTTON).isEmpty()
                        || !driver.findElements(SKIP_BUTTON).isEmpty();
            });

            if (!driver.findElements(SEARCH_TAB).isEmpty()) {
                return this;
            }
            if (!driver.findElements(SKIP_BUTTON).isEmpty()) {
                driver.findElement(SKIP_BUTTON).click();
            } else {
                driver.findElement(FORWARD_BUTTON).click();
            }
        }
        visible(SEARCH_TAB);
        return this;
    }

    public boolean isHomeDisplayed() {
        return visible(HOME_TAB).isDisplayed();
    }

    public boolean isSearchDisplayed() {
        return visible(SEARCH_TAB).isDisplayed();
    }

    public WikipediaSearchPage openSearch() {
        visible(SEARCH_TAB).click();
        wait.until(driver -> !driver.findElements(SEARCH_CARD).isEmpty()
                || !driver.findElements(CLOSE_HINT_BUTTON).isEmpty());
        if (!driver.findElements(CLOSE_HINT_BUTTON).isEmpty()) {
            driver.findElement(CLOSE_HINT_BUTTON).click();
        }
        visible(SEARCH_CARD).click();
        return new WikipediaSearchPage(driver, wait);
    }
}
