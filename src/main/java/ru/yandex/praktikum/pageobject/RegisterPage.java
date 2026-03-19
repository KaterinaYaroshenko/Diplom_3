package ru.yandex.praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class RegisterPage {
    private final WebDriver driver;

    // ЛОКАТОРЫ
    private final By loginLink = By.xpath(".//a[@href='/login']");
    private final By passwordError = By.xpath(".//p[contains(@class, 'input__error')]");

    //  локаторы без [1] и [2]
    private final By nameField = By.xpath(".//label/parent::div/input");
    private final By emailField = By.xpath(".//label/parent::div/input");
    private final By passwordField = By.xpath(".//input[@type='password']");
    private final By registerButton = By.xpath(".//button[contains(@class, 'button_button_type_primary')]");

    public RegisterPage(WebDriver driver) { this.driver = driver; }

    @Step("Нажать ссылку 'Войти'")
    public void clickLoginLink() { driver.findElement(loginLink).click(); }

    @Step("Регистрация: {name}, {email}")
    public void register(String name, String email, String password) {

        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(registerButton).click();
    }

    @Step("Проверить ошибку пароля")
    public boolean isPasswordErrorDisplayed() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(passwordError))
                .isDisplayed();
    }
}
