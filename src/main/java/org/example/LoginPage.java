package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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
    private final By registrationLink = By.xpath(".//a[text()='Зарегистрироваться']");
    private final By restorePasswordLink = By.xpath(".//a[text()='Восстановить пароль']");
    private final By loginHeader = By.xpath(".//h2[text()='Вход']");
    private final By nameField = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By regEmailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By regPasswordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By submitButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLinkFromReg = By.xpath("//a[text()='Войти']");
    private final By restoreLoginLink = By.xpath(".//a[text()='Войти']");
    private final By restoreHeader = By.xpath(".//h2[text()='Восстановление пароля']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public LoginPage openMainPage() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
        return this;
    }

    public LoginPage clickMainLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(mainLoginButton)).click();
        return this;
    }

    public LoginPage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return this;
    }

    public boolean isMainPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader)).isDisplayed();
    }

    public LoginPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    public LoginPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    public LoginPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }

    public LoginPage login(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        clickLoginButton();
        return this;
    }

    public LoginPage goToRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(registrationLink)).click();
        return this;
    }

    public LoginPage goToRestorePassword() {
        wait.until(ExpectedConditions.elementToBeClickable(restorePasswordLink)).click();
        return this;
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader)).isDisplayed();
    }

    public LoginPage fillName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        return this;
    }

    public LoginPage fillRegEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(regEmailField)).sendKeys(email);
        return this;
    }

    public LoginPage fillRegPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(regPasswordField)).sendKeys(password);
        return this;
    }

    public LoginPage clickSubmitRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
        return this;
    }

    public LoginPage goToLoginFromRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLinkFromReg)).click();
        return this;
    }

    public LoginPage goToLoginFromRestore() {
        wait.until(ExpectedConditions.elementToBeClickable(restoreLoginLink)).click();
        return this;
    }

    public boolean isRestorePageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(restoreHeader)).isDisplayed();
    }
}