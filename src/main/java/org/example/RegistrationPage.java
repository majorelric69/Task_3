package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;
import java.time.Duration;

public class RegistrationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // ============ Локаторы ============
    private final By nameField = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By submitButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By passwordError = By.xpath("//p[contains(@class,'input__error')]");
    private final By loginButton = By.xpath("//a[text()='Войти']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        TestConfig.initRestAssured();
    }


    @Step("Открытие страницы регистрации")
    public RegistrationPage open() {
        driver.get(TestConfig.BASE_URL + "/register");
        return this;
    }

    @Step("Заполнение поля Имя: {name}")
    public RegistrationPage fillName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        return this;
    }

    @Step("Заполнение поля Email: {email}")
    public RegistrationPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    @Step("Заполнение поля Пароль")
    public RegistrationPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    @Step("Клик на кнопку 'Зарегистрироваться'")
    public RegistrationPage clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
        return this;
    }

    // ============ Проверки ============

    @Step("Проверка отображения ошибки для пароля")
    public boolean isPasswordErrorDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка отображения страницы входа")
    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ============ Комплексные методы ============

    @Step("Регистрация нового пользователя через UI")
    public RegistrationPage register(String name, String email, String password) {
        fillName(name);
        fillEmail(email);
        fillPassword(password);
        clickSubmit();
        return this;
    }

    @Step("Регистрация с проверкой успешного перехода на страницу входа")
    public RegistrationPage registerAndVerifyLoginPage(String name, String email, String password) {
        register(name, email, password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
        return this;
    }

    @Step("Регистрация с проверкой ошибки для пароля")
    public RegistrationPage registerAndVerifyPasswordError(String name, String email, String password) {
        register(name, email, password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError));
        return this;
    }
}