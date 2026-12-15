package ru.master.automation.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.master.automation.pages.mobile.WikipediaArticlePage;

public class WikipediaMobileTest extends BaseMobileTest {

    @Test
    public void shouldOpenMainScreen() {
        Assert.assertTrue(homePage.isHomeDisplayed(), "Не отображается раздел Home");
        Assert.assertTrue(homePage.isSearchDisplayed(), "Не отображается кнопка поиска");
    }

    @Test
    public void shouldFindAndOpenArticle() {
        WikipediaArticlePage articlePage = homePage.openSearch()
                .searchFor("Moscow")
                .openResult("Moscow");

        Assert.assertTrue(articlePage.hasTitle("Moscow"),
                "Статья Moscow не открылась");
    }

    @Test
    public void shouldScrollToArticleSection() {
        WikipediaArticlePage articlePage = homePage.openSearch()
                .searchFor("Moscow")
                .openResult("Moscow");

        Assert.assertTrue(articlePage.scrollToSection("History"),
                "Не удалось прокрутить статью до раздела History");
    }
}
