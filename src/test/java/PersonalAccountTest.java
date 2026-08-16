
import org.example.PersonalAccountPage;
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

public class PersonalAccountTest {
    private WebDriver driver;
    private PersonalAccountPage personalAccountPage;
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
        personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.openMainPage();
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
    @Description("Проверка перехода в личный кабинет по клику на 'Личный кабинет'")
    public void shouldNavigateToPersonalAccount() {
        navigateToPersonalAccountAndVerify();
    }

    @Step("Переход в личный кабинет и проверка")
    private void navigateToPersonalAccountAndVerify() {
        personalAccountPage.clickLoginButtonOnMain();
        assertTrue("Страница входа не открылась", personalAccountPage.isLoginPageDisplayed());

        personalAccountPage.login(email, password);
        assertTrue("Главная страница не загрузилась после входа", personalAccountPage.isMainPageLoaded());

        personalAccountPage.clickPersonalAccount();

        assertTrue("Страница личного кабинета не открылась", personalAccountPage.isProfilePageDisplayed());
    }
}