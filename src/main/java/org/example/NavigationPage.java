package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class NavigationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By mainHeader = By.xpath("//h1[text()='Соберите бургер']");
    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorText = By.xpath("//p[text()='Конструктор']");
    private final By constructorLink = By.xpath("//p[text()='Конструктор']/parent::a");
    private final By logoButton = By.xpath("//div[contains(@class, 'AppHeader_header__logo')]");
    private final By emailField = By.xpath(".//input[@name='name']");
    private final By passwordField = By.xpath(".//input[@name='Пароль']");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By loginHeader = By.xpath(".//h2[text()='Вход']");
    private final By logoutButton = By.xpath("//button[text()='Выход']");

    public NavigationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public NavigationPage openMainPage() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    public NavigationPage clickLoginButtonOnMain() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonOnMain)).click();
        return this;
    }

    public NavigationPage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return this;
    }

    public NavigationPage clickConstructor() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
        } catch (Exception e) {
            wait.until(ExpectedConditions.elementToBeClickable(constructorText)).click();
        }
        return this;
    }

    public NavigationPage clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logoButton)).click();
        return this;
    }

    public boolean isMainPageLoaded() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public NavigationPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    public NavigationPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    public NavigationPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }

    public NavigationPage login(String email, String password) {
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

    public boolean isProfilePageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}