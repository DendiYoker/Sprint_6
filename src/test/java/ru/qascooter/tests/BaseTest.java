package ru.qascooter.tests;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {

    protected WebDriver driver;

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}