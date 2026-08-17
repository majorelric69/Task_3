package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;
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
        TestConfig.initRestAssured();
    }

    @Step("Открытие главной страницы")
    public NavigationPage openMainPage() {
        driver.get(TestConfig.BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Клик на кнопку 'Войти в аккаунт'")
    public NavigationPage clickLoginButtonOnMain() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonOnMain)).click();
        return this;
    }

    @Step("Клик на 'Личный кабинет'")
    public NavigationPage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return this;
    }

    @Step("Клик на 'Конструктор'")
    public NavigationPage clickConstructor() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
        } catch (Exception e) {
            wait.until(ExpectedConditions.elementToBeClickable(constructorText)).click();
        }
        return this;
    }

    @Step("Клик на логотип")
    public NavigationPage clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logoButton)).click();
        return this;
    }


    @Step("Заполнение поля Email: {email}")
    public NavigationPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    @Step("Заполнение поля Пароль")
    public NavigationPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    @Step("Клик на кнопку 'Войти'")
    public NavigationPage clickLoginButton() {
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

    @Step("Проверка отображения страницы профиля")
    public boolean isProfilePageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Получение текущего URL")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }


    @Step("Выполнение входа с email: {email}")
    public NavigationPage login(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        clickLoginButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(personalAccountButton));
        return this;
    }

    @Step("Вход через главную кнопку")
    public NavigationPage loginThroughMainButton(String email, String password) {
        clickLoginButtonOnMain();
        login(email, password);
        return this;
    }

    @Step("Переход в личный кабинет")
    public NavigationPage goToProfile() {
        clickPersonalAccount();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
        return this;
    }

    @Step("Переход в конструктор из личного кабинета")
    public NavigationPage goToConstructorFromProfile() {
        clickConstructor();
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Переход на главную через логотип из личного кабинета")
    public NavigationPage goToMainViaLogoFromProfile() {
        clickLogo();
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Полный сценарий: вход -> профиль -> конструктор")
    public NavigationPage fullNavigateToConstructorFlow(String email, String password) {
        loginThroughMainButton(email, password);
        goToProfile();
        goToConstructorFromProfile();
        return this;
    }

    @Step("Полный сценарий: вход -> профиль -> логотип")
    public NavigationPage fullNavigateToMainViaLogoFlow(String email, String password) {
        loginThroughMainButton(email, password);
        goToProfile();
        goToMainViaLogoFromProfile();
        return this;
    }
}