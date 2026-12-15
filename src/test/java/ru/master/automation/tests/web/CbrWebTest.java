package ru.master.automation.tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.master.automation.pages.web.CbrAboutPage;
import ru.master.automation.pages.web.CbrCurrencyPage;
import ru.master.automation.pages.web.CbrHomePage;
import ru.master.automation.pages.web.CbrHistoryPage;
import ru.master.automation.pages.web.CbrSearchPage;

import java.util.List;

public class CbrWebTest extends BaseWebTest {

    @Test
    public void shouldOpenHomePage() {
        CbrHomePage homePage = new CbrHomePage(driver, wait).open();

        Assert.assertTrue(homePage.isContentDisplayed(), "Основное содержимое не отображается");
        Assert.assertTrue(homePage.pageTitle().contains("Банк России"),
                "Заголовок главной страницы не содержит название сайта");
    }

    @Test
    public void shouldOpenBankHistoryFromAboutPage() {
        CbrAboutPage aboutPage = new CbrAboutPage(driver, wait).open();

        Assert.assertEquals(aboutPage.title(), "О Банке России",
                "Открылась неверная страница");
        Assert.assertTrue(aboutPage.hasDescription(), "Описание Банка России не отображается");

        CbrHistoryPage historyPage = aboutPage.openHistory();

        Assert.assertEquals(historyPage.title(), "История Банка России",
                "Страница истории не открылась");
        Assert.assertTrue(historyPage.currentUrl().endsWith("/about_br/history/"),
                "URL страницы истории отличается от ожидаемого");
    }

    @Test
    public void shouldFindKeyRateInformation() {
        CbrSearchPage searchPage = new CbrSearchPage(driver, wait)
                .open()
                .searchFor("Ключевая ставка");

        Assert.assertEquals(searchPage.title(), "Результаты поиска",
                "Страница результатов поиска не открылась");
        Assert.assertTrue(searchPage.hasResults(), "Результаты поиска не найдены");
    }

    @Test
    public void shouldOpenCurrencyRates() {
        CbrCurrencyPage currencyPage = new CbrCurrencyPage(driver, wait).open();

        Assert.assertTrue(currencyPage.title().contains("Официальные курсы валют"),
                "Открылась неверная страница");
        Assert.assertTrue(currencyPage.isTableDisplayed(), "Таблица курсов не отображается");
        Assert.assertEquals(currencyPage.tableHeaders(),
                List.of("Цифр. код", "Букв. код", "Единиц", "Валюта", "Курс"),
                "Столбцы таблицы отличаются от ожидаемых");
        Assert.assertTrue(currencyPage.hasUsDollar(), "В таблице нет курса доллара США");
    }
}
