import org.example.LoginPage;
import org.example.TestConfig;
import org.example.WebDriverCreator;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Description;
import io.restassured.response.Response;

import static org.junit.Assert.assertTrue;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private String email;
    private final String password = "Test1234";

    @Before
    public void setUp() {
        TestConfig.initRestAssured();
        email = TestConfig.generateTestEmail();
        Response response = TestConfig.registerTestUser(email, password, "Test");

        if (response.statusCode() != 200) {
            System.err.println("Ошибка создания пользователя: " + response.getBody().asString());
        }

        driver = WebDriverCreator.createWebDriver();
        loginPage = new LoginPage(driver);
        loginPage.openMainPage();
    }

    @After
    public void tearDown() {
        if (TestConfig.getAccessToken() != null) {
            try {
                TestConfig.deleteTestUser();
                System.out.println("Пользователь удален через API");
            } catch (Exception e) {
                System.err.println("Ошибка при удалении пользователя: " + e.getMessage());
            }
            TestConfig.clearToken();
        }

        if (driver != null) {
            driver.quit();
        }
    }


    @Test
    @Description("Проверка входа через кнопку 'Войти в аккаунт' на главной странице")
    public void shouldLoginThroughMainPageButton() {
        loginPage.loginThroughMainButton(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }

    @Test
    @Description("Проверка входа через кнопку 'Личный кабинет'")
    public void shouldLoginThroughPersonalAccount() {
        loginPage.loginThroughPersonalAccount(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }

    @Test
    @Description("Проверка входа через форму регистрации")
    public void shouldLoginThroughRegistrationForm() {
        loginPage.loginThroughRegistrationForm(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }

    @Test
    @Description("Проверка входа через форму восстановления пароля")
    public void shouldLoginThroughRestorePasswordForm() {
        loginPage.loginThroughRestoreForm(email, password);
        assertTrue("Главная страница не загрузилась", loginPage.isMainPageLoaded());
    }
}