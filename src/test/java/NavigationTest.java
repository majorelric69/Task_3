import org.example.NavigationPage;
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

public class NavigationTest {
    private WebDriver driver;
    private NavigationPage navigationPage;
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
        navigationPage = new NavigationPage(driver);
        navigationPage.openMainPage();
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
    @Description("Проверка перехода в конструктор по клику на 'Конструктор'")
    public void shouldNavigateToConstructor() {
        navigateToConstructorAndVerify();
    }

    @Step("Переход в конструктор и проверка")
    private void navigateToConstructorAndVerify() {
        navigationPage.clickLoginButtonOnMain();
        assertTrue("Страница входа не открылась", navigationPage.isLoginPageDisplayed());

        navigationPage.login(email, password);
        assertTrue("Главная страница не загрузилась", navigationPage.isMainPageLoaded());

        navigationPage.clickPersonalAccount();
        assertTrue("Страница личного кабинета не открылась", navigationPage.isProfilePageDisplayed());

        navigationPage.clickConstructor();

        assertTrue("Главная страница не загрузилась", navigationPage.isMainPageLoaded());
    }

    @Test
    @Description("Проверка перехода на главную по клику на логотип")
    public void shouldNavigateToMainPageByLogo() {
        navigateToMainPageByLogoAndVerify();
    }

    @Step("Переход на главную по логотипу и проверка")
    private void navigateToMainPageByLogoAndVerify() {
        navigationPage.clickLoginButtonOnMain();
        assertTrue("Страница входа не открылась", navigationPage.isLoginPageDisplayed());

        navigationPage.login(email, password);
        assertTrue("Главная страница не загрузилась", navigationPage.isMainPageLoaded());

        navigationPage.clickPersonalAccount();
        assertTrue("Страница личного кабинета не открылась", navigationPage.isProfilePageDisplayed());

        navigationPage.clickLogo();

        assertTrue("Главная страница не загрузилась", navigationPage.isMainPageLoaded());
    }
}