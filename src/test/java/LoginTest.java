import org.example.LoginPage;
import org.example.WebDriverCreator;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static org.junit.Assert.assertTrue;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private String email;
    private final String password = "Test1234";
    private String accessToken;

    @Before
    public void setUp() {
        email = "testuser" + System.currentTimeMillis() + "@test.com";
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"Test\"}", email, password))
                .post("/api/auth/register");

        if (response.statusCode() == 200) {
            accessToken = response.jsonPath().getString("accessToken");
        }

        driver = WebDriverCreator.createWebDriver();
        loginPage = new LoginPage(driver);
        loginPage.openMainPage();
    }

    @After
    public void tearDown() {
            driver.quit();
    }

    @Test
    @Description("Проверка входа через кнопку 'Войти в аккаунт' на главной странице")
    public void shouldLoginThroughMainPageButton() {
        loginThroughMainPageButtonAndVerify();
    }

    @Step("Вход через кнопку на главной странице")
    private void loginThroughMainPageButtonAndVerify() {
        loginPage.clickMainLoginButton();
        assertTrue("Страница входа не открылась", loginPage.isLoginPageDisplayed());
        loginPage.login(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }

    @Test
    @Description("Проверка входа через кнопку 'Личный кабинет'")
    public void shouldLoginThroughPersonalAccount() {
        loginThroughPersonalAccountAndVerify();
    }

    @Step("Вход через личный кабинет")
    private void loginThroughPersonalAccountAndVerify() {
        loginPage.clickPersonalAccount();
        assertTrue("Страница входа не открылась", loginPage.isLoginPageDisplayed());
        loginPage.login(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }

    @Test
    @Description("Проверка входа через форму регистрации")
    public void shouldLoginThroughRegistrationForm() {
        loginThroughRegistrationFormAndVerify();
    }

    @Step("Вход через форму регистрации")
    private void loginThroughRegistrationFormAndVerify() {
        loginPage.clickMainLoginButton();
        assertTrue("Страница входа не открылась", loginPage.isLoginPageDisplayed());
        loginPage.goToRegistration();
        loginPage.goToLoginFromRegistration();
        assertTrue("Страница входа не открылась", loginPage.isLoginPageDisplayed());
        loginPage.login(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }

    @Test
    @Description("Проверка входа через форму восстановления пароля")
    public void shouldLoginThroughRestorePasswordForm() {
        loginThroughRestorePasswordFormAndVerify();
    }

    @Step("Вход через форму восстановления пароля")
    private void loginThroughRestorePasswordFormAndVerify() {
        loginPage.clickMainLoginButton();
        assertTrue("Страница входа не открылась", loginPage.isLoginPageDisplayed());
        loginPage.goToRestorePassword();
        assertTrue("Страница восстановления пароля не открылась", loginPage.isRestorePageDisplayed());
        loginPage.goToLoginFromRestore();
        assertTrue("Страница входа не открылась", loginPage.isLoginPageDisplayed());
        loginPage.login(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }
}