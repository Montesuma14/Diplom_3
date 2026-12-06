package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import models.MainPage;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Переход к разделу \"Булки\"")
    @Description("Проверка переключения на булки после выбора соусов")
    public void switchToBunsTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        assertTrue("Раздел \"Соусы\" не выбран", mainPage.isSaucesTabSelected());
        mainPage.clickBunsTab();
        assertTrue("Раздел \"Булки\" не выбран", mainPage.isBunsTabSelected());
    }

    @Test
    @DisplayName("Переход к разделу \"Соусы\"")
    @Description("Проверка переключения с булок на соусы")
    public void switchToSaucesTest() {
        MainPage mainPage = new MainPage(driver);
        assertTrue("Раздел \"Булки\" не выбран по умолчанию", mainPage.isBunsTabSelected());
        mainPage.clickSaucesTab();
        assertTrue("Раздел \"Соусы\" не выбран", mainPage.isSaucesTabSelected());
    }

    @Test
    @DisplayName("Переход к разделу \"Начинки\"")
    @Description("Проверка переключения с булок на начинки")
    public void switchToFillingsTest() {
        MainPage mainPage = new MainPage(driver);
        assertTrue("Раздел \"Булки\" не выбран по умолчанию", mainPage.isBunsTabSelected());
        mainPage.clickFillingsTab();
        assertTrue("Раздел \"Начинки\" не выбран", mainPage.isFillingsTabSelected());
    }
}
