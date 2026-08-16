import org.example.ConstructorPage;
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

public class ConstructorTest {
    private WebDriver driver;
    private ConstructorPage constructorPage;
    private String email;
    private final String password = "Test1234";

    @Before
    public void setUp() {
        email = "testuser" + System.currentTimeMillis() + "@test.com";
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"Test\"}", email, password))
                .post("/api/auth/register");

        driver = WebDriverCreator.createWebDriver();
        constructorPage = new ConstructorPage(driver);
        constructorPage.openMainPage();
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    @Description("Проверка перехода в раздел 'Соусы' при клике на таб 'Соусы'")
    public void shouldSwitchToSaucesTab() {
        System.out.println("Начальный активный таб: " + constructorPage.getActiveTabText());
        clickSaucesTabAndVerify();
    }

    @Step("Клик на таб 'Соусы' и проверка")
    public void clickSaucesTabAndVerify() {
        constructorPage.clickSaucesTab();
        System.out.println("Активный таб после клика на 'Соусы': " + constructorPage.getActiveTabText());
        assertTrue("Таб 'Соусы' не стал активным", constructorPage.isSaucesTabActive());
        assertTrue("Раздел 'Соусы' не отображается", constructorPage.isSaucesSectionVisible());
    }

    @Test
    @Description("Проверка перехода в раздел 'Начинки' при клике на таб 'Начинки'")
    public void shouldSwitchToFillingsTab() {
        System.out.println("Начальный активный таб: " + constructorPage.getActiveTabText());
        clickFillingsTabAndVerify();
    }

    @Step("Клик на таб 'Начинки' и проверка")
    public void clickFillingsTabAndVerify() {
        constructorPage.clickFillingsTab();
        System.out.println("Активный таб после клика на 'Начинки': " + constructorPage.getActiveTabText());
        assertTrue("Таб 'Начинки' не стал активным", constructorPage.isFillingsTabActive());
        assertTrue("Раздел 'Начинки' не отображается", constructorPage.isFillingsSectionVisible());
    }

    @Test
    @Description("Проверка перехода в раздел 'Булки' при клике на таб 'Булки'")
    public void shouldSwitchToBunsTab() {
        System.out.println("Начальный активный таб: " + constructorPage.getActiveTabText());
        switchToSauces();
        clickBunsTabAndVerify();
    }

    @Step("Переключение на таб 'Соусы'")
    public void switchToSauces() {
        constructorPage.clickSaucesTab();
        System.out.println("Активный таб после клика на 'Соусы': " + constructorPage.getActiveTabText());
        assertTrue("Не удалось переключиться на 'Соусы'", constructorPage.isSaucesTabActive());
    }

    @Step("Клик на таб 'Булки' и проверка")
    public void clickBunsTabAndVerify() {
        constructorPage.clickBunsTab();
        System.out.println("Активный таб после клика на 'Булки': " + constructorPage.getActiveTabText());
        assertTrue("Таб 'Булки' не стал активным", constructorPage.isBunsTabActive());
        assertTrue("Раздел 'Булки' не отображается", constructorPage.isBunsSectionVisible());
    }
}