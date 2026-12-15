package ru.master.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.master.automation.config.TestConfig;

public class CbrAboutPage extends BasePage {
    private static final By TITLE = By.cssSelector("h1 .referenceable");
    private static final By DESCRIPTION = By.cssSelector(".lead-text-bold");
    private static final By HISTORY_LINK = By.cssSelector(
            ".page-nav_item a[href='/about_br/history/']");

    public CbrAboutPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public CbrAboutPage open() {
        driver.get(TestConfig.baseUrl() + "/about_br/");
        visible(TITLE);
        return this;
    }

    public String title() {
        return visible(TITLE).getText().replace('\u00A0', ' ');
    }

    public boolean hasDescription() {
        return visible(DESCRIPTION).isDisplayed();
    }

    public CbrHistoryPage openHistory() {
        click(HISTORY_LINK);
        return new CbrHistoryPage(driver, wait);
    }
}
