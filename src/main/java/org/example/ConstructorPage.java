package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ConstructorPage {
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

    public ConstructorPage openMainPage() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    public ConstructorPage clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
        waitForTabUpdate();
        return this;
    }

    public ConstructorPage clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
        waitForTabUpdate();
        return this;
    }

    public ConstructorPage clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
        waitForTabUpdate();
        return this;
    }

    private void waitForTabUpdate() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isBunsTabActive() {
        try {
            String activeTabText = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab)).getText();
            return activeTabText.equals("Булки");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSaucesTabActive() {
        try {
            String activeTabText = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab)).getText();
            return activeTabText.equals("Соусы");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFillingsTabActive() {
        try {
            String activeTabText = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab)).getText();
            return activeTabText.equals("Начинки");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isBunsSectionVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(bunsSection)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSaucesSectionVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(saucesSection)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFillingsSectionVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsSection)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getActiveTabText() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab)).getText();
        } catch (Exception e) {
            return "";
        }
    }
}