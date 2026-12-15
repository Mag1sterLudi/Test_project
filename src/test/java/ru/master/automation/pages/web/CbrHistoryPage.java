package ru.master.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CbrHistoryPage extends BasePage {
    private static final By TITLE = By.cssSelector(".titles h1");

    public CbrHistoryPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String title() {
        return visible(TITLE).getText();
    }
}
