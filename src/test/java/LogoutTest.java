import org.example.LogoutPage;
import org.example.TestConfig;
import org.example.WebDriverCreator;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Description;
import io.restassured.response.Response;

import static org.junit.Assert.assertTrue;

public class LogoutTest {
    private WebDriver driver;
    private LogoutPage logoutPage;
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
        logoutPage = new LogoutPage(driver);
        logoutPage.openMainPage();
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
    @Description("Проверка выхода из аккаунта по кнопке 'Выйти' в личном кабинете")
    public void shouldLogoutFromPersonalAccount() {
        logoutPage.clickLoginButtonOnMain();
        assertTrue("Страница входа не открылась", logoutPage.isLoginPageDisplayed());
        logoutPage.login(email, password);

        logoutPage.clickPersonalAccount();
        assertTrue("Кнопка 'Выйти' не отображается", logoutPage.isLogoutButtonDisplayed());
        logoutPage.clickLogoutButton();

        assertTrue("Не перебросило на страницу входа", logoutPage.isLoginPageDisplayed());
    }
}