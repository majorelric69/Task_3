package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class WebDriverCreator {


    public static WebDriver createWebDriver() {
        String browser = System.getProperty("browser", "chrome");

        WebDriver driver;
        switch (browser) {
            case "yandex":
                driver = createYandexDriver();
                break;
            case "chrome":
            default:
                driver = createChromeDriver();
                break;
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        try {
            driver.manage().window().maximize();
        } catch (Exception e) {
            System.out.println("Не удалось максимизировать окно: " + e.getMessage());

            try {
                org.openqa.selenium.Dimension dimension = new org.openqa.selenium.Dimension(1920, 1080);
                driver.manage().window().setSize(dimension);
            } catch (Exception ex) {
                System.out.println("Не удалось установить размер окна: " + ex.getMessage());
            }
        }

        return driver;
    }

    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        String browserPath = System.getenv("YANDEX_BROWSER_PATH");
        if (browserPath == null || browserPath.trim().isEmpty()) {
            browserPath = "C:/Program Files/Yandex/YandexBrowser/Application/browser.exe";
            System.out.println("Использую путь к Яндекс Браузеру по умолчанию: " + browserPath);
        } else {
            System.out.println("Использую путь из переменной окружения: " + browserPath);
        }

        ChromeOptions options = new ChromeOptions();
        options.setBinary(browserPath);
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");


        System.setProperty("webdriver.chrome.driver", "C:/drivers/chromedriver.exe");

        return new ChromeDriver(options);
    }
}
