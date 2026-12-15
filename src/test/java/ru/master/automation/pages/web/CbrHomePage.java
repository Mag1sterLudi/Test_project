package ru.master.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.master.automation.config.TestConfig;

public class CbrHomePage extends BasePage {
    private static final By CONTENT = By.id("content");

    public CbrHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public CbrHomePage open() {
        driver.get(TestConfig.baseUrl());
        visible(CONTENT);
        return this;
    }

    public boolean isContentDisplayed() {
        return visible(CONTENT).isDisplayed();
    }

    public String pageTitle() {
        return driver.getTitle();
    }
}
