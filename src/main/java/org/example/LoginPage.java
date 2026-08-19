package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;
import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By mainLoginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By mainHeader = By.xpath("//h1[text()='Соберите бургер']");

    private final By emailField = By.xpath(".//input[@name='name']");
    private final By passwordField = By.xpath(".//input[@name='Пароль']");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By loginHeader = By.xpath(".//h2[text()='Вход']");

    private final By registrationLink = By.xpath(".//a[text()='Зарегистрироваться']");
    private final By restorePasswordLink = By.xpath(".//a[text()='Восстановить пароль']");
    private final By loginLinkFromReg = By.xpath("//a[text()='Войти']");
    private final By restoreLoginLink = By.xpath(".//a[text()='Войти']");
    private final By restoreHeader = By.xpath(".//h2[text()='Восстановление пароля']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        TestConfig.initRestAssured();
    }

    @Step("Открытие главной страницы")
    public LoginPage openMainPage() {
        driver.get(TestConfig.BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Клик на кнопку 'Войти в аккаунт'")
    public LoginPage clickMainLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(mainLoginButton)).click();
        return this;
    }

    @Step("Клик на 'Личный кабинет'")
    public LoginPage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return this;
    }

    @Step("Переход на страницу регистрации")
    public LoginPage goToRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(registrationLink)).click();
        return this;
    }

    @Step("Переход на страницу восстановления пароля")
    public LoginPage goToRestorePassword() {
        wait.until(ExpectedConditions.elementToBeClickable(restorePasswordLink)).click();
        return this;
    }

    @Step("Переход на страницу входа из формы регистрации")
    public LoginPage goToLoginFromRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLinkFromReg)).click();
        return this;
    }

    @Step("Переход на страницу входа из формы восстановления пароля")
    public LoginPage goToLoginFromRestore() {
        wait.until(ExpectedConditions.elementToBeClickable(restoreLoginLink)).click();
        return this;
    }


    @Step("Заполнение поля Email: {email}")
    public LoginPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    @Step("Заполнение поля Пароль")
    public LoginPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    @Step("Клик на кнопку 'Войти'")
    public LoginPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }


    @Step("Проверка загрузки главной страницы")
    public boolean isMainPageLoaded() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка отображения страницы входа")
    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка отображения страницы восстановления пароля")
    public boolean isRestorePageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(restoreHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    @Step("Выполнение входа с email: {email}")
    public LoginPage login(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        clickLoginButton();
        return this;
    }

    @Step("Вход через кнопку на главной странице")
    public LoginPage loginThroughMainButton(String email, String password) {
        clickMainLoginButton();
        login(email, password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Вход через личный кабинет")
    public LoginPage loginThroughPersonalAccount(String email, String password) {
        clickPersonalAccount();
        login(email, password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Вход через форму регистрации")
    public LoginPage loginThroughRegistrationForm(String email, String password) {
        clickMainLoginButton();
        goToRegistration();
        goToLoginFromRegistration();
        login(email, password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Вход через форму восстановления пароля")
    public LoginPage loginThroughRestoreForm(String email, String password) {
        clickMainLoginButton();
        goToRestorePassword();
        goToLoginFromRestore();
        login(email, password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }
}