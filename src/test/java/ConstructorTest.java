import org.example.ConstructorPage;
import org.example.WebDriverCreator;
import org.example.TestConfig;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Description;

import static org.junit.Assert.assertTrue;

public class ConstructorTest {
    private WebDriver driver;
    private ConstructorPage constructorPage;
    private String email;

    @Before
    public void setUp() {
        TestConfig.initRestAssured();

        driver = WebDriverCreator.createWebDriver();
        constructorPage = new ConstructorPage(driver);
        constructorPage.openMainPage();
    }

    @After
    public void tearDown() {
        if (TestConfig.getAccessToken() != null) {
            Response response = TestConfig.deleteTestUser();
            System.out.println("Пользователь удален. Статус: " + response.getStatusCode());
            TestConfig.clearToken();
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Description("Проверка перехода в раздел 'Соусы' при клике на таб 'Соусы'")
    public void shouldSwitchToSaucesTab() {
        constructorPage
                .clickSaucesTab()
                .verifyActiveTab("Соусы")
                .verifySectionVisible("Соусы");
    }

    @Test
    @Description("Проверка перехода в раздел 'Начинки' при клике на таб 'Начинки'")
    public void shouldSwitchToFillingsTab() {
        constructorPage
                .clickFillingsTab()
                .verifyActiveTab("Начинки")
                .verifySectionVisible("Начинки");
    }

    @Test
    @Description("Проверка перехода в раздел 'Булки' при клике на таб 'Булки'")
    public void shouldSwitchToBunsTab() {
        constructorPage
                .clickSaucesTab()
                .verifyActiveTab("Соусы")
                .clickBunsTab()
                .verifyActiveTab("Булки")
                .verifySectionVisible("Булки");
    }
}