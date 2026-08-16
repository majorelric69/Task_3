import org.example.WebDriverCreator;
import io.restassured.RestAssured;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.example.RegistrationPage;
import java.util.UUID;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class RegisterTest {
    private WebDriver driver;
    private RegistrationPage page;
    private String email;
    private String password = "password123";

    @Before
    public void setUp() {
        driver = WebDriverCreator.createWebDriver();
        assertNotNull("Драйвер не создан", driver);
        page = new RegistrationPage(driver);
        email = "user" + UUID.randomUUID().toString().substring(0, 8) + "@test.com";
    }

    @After
    public void tearDown() {
        if (email != null) {
            deleteUser();
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void successfulRegistration() {
        page.open();
        page.fillName("Test User");
        page.fillEmail(email);
        page.fillPassword(password);
        page.clickSubmit();

        assertTrue(page.isLoginPageDisplayed());
    }

    @Test
    public void errorWithInvalidPassword() {
        page.open();
        page.fillName("Test User");
        page.fillEmail(email);
        page.fillPassword("12345");
        page.clickSubmit();

        assertTrue(page.isPasswordErrorDisplayed());
    }

    private void deleteUser() {
        try {
            String token = RestAssured.given()
                    .contentType("application/json")
                    .body("{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}")
                    .post("https://qa-stellarburgers.education-services.ru/api/auth/login")
                    .jsonPath().getString("accessToken");

            if (token != null) {
                RestAssured.given()
                        .header("Authorization", token)
                        .delete("https://qa-stellarburgers.education-services.ru/api/auth/user");
            }
        } catch (Exception e) {
            System.out.println("User not deleted: " + e.getMessage());
        }
    }
}