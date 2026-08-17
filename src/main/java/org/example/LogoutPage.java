package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;
import java.time.Duration;

public class LogoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // ============ Локаторы ============
    private final By mainHeader = By.xpath("//h1[text()='Соберите бургер']");
    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By emailField = By.xpath(".//input[@name='name']");
    private final By passwordField = By.xpath(".//input[@name='Пароль']");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By loginHeader = By.xpath(".//h2[text()='Вход']");
    private final By logoutButton = By.xpath("//button[text()='Выход']");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        TestConfig.initRestAssured();
    }

    @Step("Открытие главной страницы")
    public LogoutPage openMainPage() {
        driver.get(TestConfig.BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Клик на кнопку 'Войти в аккаунт'")
    public LogoutPage clickLoginButtonOnMain() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonOnMain)).click();
        return this;
    }

    @Step("Клик на 'Личный кабинет'")
    public LogoutPage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return this;
    }

    @Step("Заполнение поля Email: {email}")
    public LogoutPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    @Step("Заполнение поля Пароль")
    public LogoutPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    @Step("Клик на кнопку 'Войти'")
    public LogoutPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }

    @Step("Выполнение входа")
    public LogoutPage login(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        clickLoginButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(personalAccountButton));
        return this;
    }

    @Step("Клик на кнопку 'Выйти'")
    public LogoutPage clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return this;
    }

    @Step("Проверка отображения страницы входа")
    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка отображения кнопки 'Выйти' (пользователь авторизован)")
    public boolean isLogoutButtonDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}