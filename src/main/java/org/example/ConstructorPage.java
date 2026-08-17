package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;
import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class ConstructorPage {
    private static final String MAIN_PAGE_URL = TestConfig.BASE_URL;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By mainHeader = By.xpath("//h1[text()='Соберите бургер']");

    private final By bunsTab = By.xpath("//span[text()='Булки']/parent::div[contains(@class, 'tab_tab')]");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/parent::div[contains(@class, 'tab_tab')]");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/parent::div[contains(@class, 'tab_tab')]");

    private final By activeTab = By.xpath("//div[contains(@class, 'tab_tab_type_current')]//span");

    private final By bunsSection = By.xpath("//h2[text()='Булки']");
    private final By saucesSection = By.xpath("//h2[text()='Соусы']");
    private final By fillingsSection = By.xpath("//h2[text()='Начинки']");

    public ConstructorPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открытие главной страницы")
    public ConstructorPage openMainPage() {
        driver.get(MAIN_PAGE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Клик на таб 'Булки'")
    public ConstructorPage clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, "Булки"));
        return this;
    }

    @Step("Клик на таб 'Соусы'")
    public ConstructorPage clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, "Соусы"));
        return this;
    }

    @Step("Клик на таб 'Начинки'")
    public ConstructorPage clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, "Начинки"));
        return this;
    }

    @Step("Проверка, что активен таб с текстом: {expectedText}")
    public ConstructorPage verifyActiveTab(String expectedText) {
        String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab)).getText();
        assertTrue("Активный таб '" + actualText + "' не соответствует ожидаемому '" + expectedText + "'",
                actualText.equals(expectedText));
        return this;
    }

    @Step("Проверка видимости раздела: {sectionName}")
    public ConstructorPage verifySectionVisible(String sectionName) {
        By sectionLocator;
        switch (sectionName) {
            case "Булки":
                sectionLocator = bunsSection;
                break;
            case "Соусы":
                sectionLocator = saucesSection;
                break;
            case "Начинки":
                sectionLocator = fillingsSection;
                break;
            default:
                throw new IllegalArgumentException("Неизвестный раздел: " + sectionName);
        }
        assertTrue("Раздел '" + sectionName + "' не отображается",
                wait.until(ExpectedConditions.visibilityOfElementLocated(sectionLocator)).isDisplayed());
        return this;
    }

}