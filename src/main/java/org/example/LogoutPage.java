package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LogoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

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
    }

    public LogoutPage openMainPage() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    public LogoutPage clickLoginButtonOnMain() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonOnMain)).click();
        return this;
    }

    public LogoutPage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return this;
    }

    public LogoutPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    public LogoutPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    public LogoutPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }

    public LogoutPage login(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        clickLoginButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(personalAccountButton));
        return this;
    }

    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public LogoutPage clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return this;
    }

    public boolean isProfilePageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isUserLoggedOut() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(logoutButton));
        } catch (Exception e) {
            return true;
        }
    }

    public boolean isUserNotLoggedIn() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButtonOnMain)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}