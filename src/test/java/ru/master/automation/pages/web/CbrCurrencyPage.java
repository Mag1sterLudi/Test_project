package ru.master.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.master.automation.config.TestConfig;

import java.util.List;

public class CbrCurrencyPage extends BasePage {
    private static final By TITLE = By.cssSelector("h1 .referenceable");
    private static final By TABLE = By.cssSelector("table.data");
    private static final By TABLE_HEADERS = By.cssSelector("table.data th");
    private static final By USD_ROW = By.xpath("//td[text()='Доллар США']");

    public CbrCurrencyPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public CbrCurrencyPage open() {
        driver.get(TestConfig.baseUrl() + "/currency_base/daily/");
        visible(TABLE);
        return this;
    }

    public String title() {
        return visible(TITLE).getText();
    }

    public boolean isTableDisplayed() {
        return visible(TABLE).isDisplayed();
    }

    public List<String> tableHeaders() {
        visible(TABLE);
        return driver.findElements(TABLE_HEADERS).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }

    public boolean hasUsDollar() {
        return visible(USD_ROW).isDisplayed();
    }
}
