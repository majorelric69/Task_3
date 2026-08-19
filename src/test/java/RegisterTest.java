import org.example.RegistrationPage;
import org.example.TestConfig;
import org.example.WebDriverCreator;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Description;
import io.restassured.response.Response;

import static org.junit.Assert.assertTrue;

public class RegisterTest {
    private WebDriver driver;
    private RegistrationPage registrationPage;
    private String testEmail;
    private String testPassword;

    @Before
    public void setUp() {
        TestConfig.initRestAssured();
        driver = WebDriverCreator.createWebDriver();
        registrationPage = new RegistrationPage(driver);
        registrationPage.open();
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
    @Description("Проверка успешной регистрации с корректными данными")
    public void shouldRegisterSuccessfully() {
        String email = TestConfig.generateTestEmail();
        String password = "Test1234";
        String name = "Test User";
        testEmail = email;
        testPassword = password;
        registrationPage.registerAndVerifyLoginPage(name, email, password);
        assertTrue("Страница входа не открылась", registrationPage.isLoginPageDisplayed());
        TestConfig.loginUser(testEmail, testPassword);

    }

    @Test
    @Description("Проверка ошибки при регистрации с некорректным паролем (менее 6 символов)")
    public void shouldShowErrorForInvalidPassword() {
        String email = TestConfig.generateTestEmail();
        String invalidPassword = "12345"; // Пароль меньше 6 символов
        String name = "Test User";
        testEmail = email;
        registrationPage.registerAndVerifyPasswordError(name, email, invalidPassword);
        assertTrue("Ошибка для пароля не отобразилась", registrationPage.isPasswordErrorDisplayed());
        System.out.println("Пользователь не создан (некорректный пароль), удаление не требуется");
    }
}