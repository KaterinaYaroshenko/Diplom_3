package ru.yandex.praktikum;

import io.qameta.allure.Description; // Добавила
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Test;
import ru.yandex.praktikum.config.Endpoints;
import ru.yandex.praktikum.pageobject.MainPage;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Раздел Соусы")
    @Description("Проверка перехода к разделу 'Соусы' в конструкторе бургеров")
    public void switchToSauceTest() {
        driver.get(Endpoints.BASE_URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        mainPage.clickTab(2);
        Assert.assertTrue(mainPage.isTabActive(2));
    }

    @Test
    @DisplayName("Раздел Начинки")
    @Description("Проверка перехода к разделу 'Начинки' в конструкторе бургеров")
    public void switchToFillingTest() {
        driver.get(Endpoints.BASE_URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        mainPage.clickTab(3);
        Assert.assertTrue(mainPage.isTabActive(3));
    }

    @Test
    @DisplayName("Раздел Булки")
    @Description("Проверка перехода к разделу 'Булки' после переключения на другой раздел")
    public void switchToBunTest() {
        driver.get(Endpoints.BASE_URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        mainPage.clickTab(2);
        mainPage.clickTab(1);
        Assert.assertTrue(mainPage.isTabActive(1));
    }
}
