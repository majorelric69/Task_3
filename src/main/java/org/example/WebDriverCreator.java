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
        // Настройки безопасности и игнорирование SSL/сертификатов
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--ignore-ssl-errors");
        options.addArguments("--allow-insecure-localhost");

        // Отключаем прокси
        options.addArguments("--no-proxy-server");

        // Дополнительные опции для стабильной работы
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");

        // Дополнительные настройки безопасности
        options.addArguments("--disable-web-security");
        options.addArguments("--disable-features=VizDisplayCompositor");
        options.addArguments("--disable-features=IsolateOrigins,site-per-process");

        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        String yandexBrowserPath = System.getenv("YANDEX_BROWSER_PATH");
        if (yandexBrowserPath == null || yandexBrowserPath.trim().isEmpty()) {
            throw new RuntimeException("Переменная окружения YANDEX_BROWSER_PATH не установлена");
        }

        String chromeDriverPath = System.getenv("CHROME_DRIVER_PATH");
        if (chromeDriverPath != null && !chromeDriverPath.trim().isEmpty()) {
            System.setProperty("webdriver.chrome.driver", chromeDriverPath);
        }


        ChromeOptions options = new ChromeOptions();
        options.setBinary(yandexBrowserPath);
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        return new ChromeDriver(options);
    }
}