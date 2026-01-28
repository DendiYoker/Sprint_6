package ru.qascooter.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import ru.qascooter.enums.Browser;

public class WebDriverFactory {

    public static WebDriver createDriver(Browser browser) {
        WebDriver driver;

        switch (browser) {
            case FIREFOX:
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                // Опциональные настройки:
                // firefoxOptions.addArguments("--headless");
                // firefoxOptions.addArguments("--width=1920");
                // firefoxOptions.addArguments("--height=1080");
                // WebDriverManager сам скачает нужный geckodriver
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver(firefoxOptions);
                break;

            case CHROME:
            default:
                //ChromeOptions options = new ChromeOptions();
                //options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }

        // Общие настройки
        //driver.manage().window().maximize();
        return driver;
    }
}