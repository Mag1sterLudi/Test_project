package ru.master.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.master.automation.config.TestConfig;

public class CbrSearchPage extends BasePage {
    private static final By TITLE = By.cssSelector("h1 .referenceable");
    private static final By SEARCH_FIELD = By.id("Text");
    private static final By SEARCH_BUTTON = By.cssSelector("#SearchForm button[type='submit']");
    private static final By RESULT = By.cssSelector(
            ".cross-results:not(.search-possibly) .cross-result .title a");

    public CbrSearchPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public CbrSearchPage open() {
        driver.get(TestConfig.baseUrl() + "/search/");
        visible(SEARCH_FIELD);
        return this;
    }

    public CbrSearchPage searchFor(String query) {
        WebElement field = visible(SEARCH_FIELD);
        field.clear();
        field.sendKeys(query);
        click(SEARCH_BUTTON);
        visible(RESULT);
        return this;
    }

    public String title() {
        return visible(TITLE).getText();
    }

    public boolean hasResults() {
        return visible(RESULT).isDisplayed();
    }
}
