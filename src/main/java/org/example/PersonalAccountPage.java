package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;
import java.time.Duration;

public class PersonalAccountPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // ============ Локаторы ============
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By mainHeader = By.xpath("//h1[text()='Соберите бургер']");
    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By emailField = By.xpath(".//input[@name='name']");
    private final By passwordField = By.xpath(".//input[@name='Пароль']");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By loginHeader = By.xpath(".//h2[text()='Вход']");
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileContainer = By.xpath("//div[contains(@class, 'Account')]");

    public PersonalAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        TestConfig.initRestAssured();
    }

    // ============ Методы навигации ============

    @Step("Открытие главной страницы")
    public PersonalAccountPage openMainPage() {
        driver.get(TestConfig.BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Клик на кнопку 'Войти в аккаунт'")
    public PersonalAccountPage clickLoginButtonOnMain() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonOnMain)).click();
        return this;
    }

    @Step("Клик на 'Личный кабинет'")
    public PersonalAccountPage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return this;
    }

    // ============ Методы заполнения форм ============

    @Step("Заполнение поля Email: {email}")
    public PersonalAccountPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    @Step("Заполнение поля Пароль")
    public PersonalAccountPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    @Step("Клик на кнопку 'Войти'")
    public PersonalAccountPage clickLoginButton() {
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

    @Step("Проверка отображения страницы личного кабинета")
    public boolean isProfilePageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).isDisplayed();
        } catch (Exception e) {
            try {
                return wait.until(ExpectedConditions.visibilityOfElementLocated(profileContainer)).isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    @Step("Получение текущего URL")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }


    @Step("Выполнение входа с email: {email}")
    public PersonalAccountPage login(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        clickLoginButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Вход через главную кнопку")
    public PersonalAccountPage loginThroughMainButton(String email, String password) {
        clickLoginButtonOnMain();
        login(email, password);
        return this;
    }

    @Step("Переход в личный кабинет")
    public PersonalAccountPage goToProfile() {
        clickPersonalAccount();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
        return this;
    }

    @Step("Полный сценарий: вход -> личный кабинет")
    public PersonalAccountPage fullNavigateToProfileFlow(String email, String password) {
        loginThroughMainButton(email, password);
        goToProfile();
        return this;
    }
}