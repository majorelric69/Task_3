
import org.example.LogoutPage;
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

public class LogoutTest {
    private WebDriver driver;
    private LogoutPage logoutPage;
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
        logoutPage = new LogoutPage(driver);
        logoutPage.openMainPage();
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            RestAssured.given()
                    .header("Authorization", accessToken)
                    .delete("/api/auth/user");
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Description("Проверка выхода из аккаунта по кнопке 'Выйти' в личном кабинете")
    public void shouldLogoutFromPersonalAccount() {
        logoutFromPersonalAccountAndVerify();
    }

    @Step("Выход из личного кабинета и проверка")
    private void logoutFromPersonalAccountAndVerify() {
        logoutPage.clickLoginButtonOnMain();
        assertTrue("Страница входа не открылась", logoutPage.isLoginPageDisplayed());

        logoutPage.login(email, password);

        logoutPage.clickPersonalAccount();
        assertTrue("Страница личного кабинета не открылась", logoutPage.isProfilePageDisplayed());

        logoutPage.clickLogoutButton();

        assertTrue("Пользователь не вышел из аккаунта", logoutPage.isLoginPageDisplayed());
        assertTrue("Кнопка 'Выйти' все еще отображается", logoutPage.isUserLoggedOut());
    }

    @Test
    @Description("Проверка, что после выхода кнопка 'Войти в аккаунт' отображается на главной")
    public void shouldShowLoginButtonAfterLogout() {
        logoutAndCheckLoginButton();
    }

    @Step("Выход и проверка кнопки входа на главной")
    private void logoutAndCheckLoginButton() {
        logoutPage.clickLoginButtonOnMain();
        assertTrue("Страница входа не открылась", logoutPage.isLoginPageDisplayed());

        logoutPage.login(email, password);

        logoutPage.clickPersonalAccount();
        assertTrue("Страница личного кабинета не открылась", logoutPage.isProfilePageDisplayed());

        logoutPage.clickLogoutButton();

        assertTrue("Не перебросило на страницу входа", logoutPage.isLoginPageDisplayed());

        logoutPage.openMainPage();
        assertTrue("Кнопка 'Войти в аккаунт' не отображается", logoutPage.isUserNotLoggedIn());
    }
}