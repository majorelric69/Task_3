import org.example.PersonalAccountPage;
import org.example.TestConfig;
import org.example.WebDriverCreator;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Description;
import io.restassured.response.Response;

import static org.junit.Assert.assertTrue;

public class PersonalAccountTest {
    private WebDriver driver;
    private PersonalAccountPage personalAccountPage;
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
        personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.openMainPage();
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
    @Description("Проверка перехода в личный кабинет по клику на 'Личный кабинет'")
    public void shouldNavigateToPersonalAccount() {
        personalAccountPage.fullNavigateToProfileFlow(email, password);
        assertTrue("Страница личного кабинета не открылась", personalAccountPage.isProfilePageDisplayed());
    }
}