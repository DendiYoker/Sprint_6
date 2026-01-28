package ru.qascooter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class OrderFirstPage {

    private WebDriver driver;
    //блок кнопок
    private By buttonNext = By.xpath("//div[@class='Order_NextButton__1_rCA']/button[text()='Далее']");

    //блок полей
    //поле Имя
    private By nameUserField = By.xpath(".//input[contains(@placeholder, 'Имя')]");
    //поле Фамилия
    private By surnameUserField = By.xpath(".//input[contains(@placeholder, 'Фамилия')]");
    //поле Метро
    private By metroInput = By.xpath(".//input[contains(@placeholder, 'Станция метро')]");
    private By metroOption = By.xpath(".//div[@class='Order_Text__2broi']");
    //поле адрес куда привезти
    private By addresUserField= By.xpath(".//input[contains(@placeholder, 'Адрес')]");
    //поле номер телефона
    private By phoneNumberUserField = By.xpath(".//input[contains(@placeholder, 'Телефон')]");


    public OrderFirstPage(WebDriver driver){
        this.driver = driver;
    }

    //метод заполнения полей 1 страница
    public void setOrderFieldFirstPage(List<String> data){
        driver.findElement(nameUserField).sendKeys(data.get(0));
        driver.findElement(surnameUserField).sendKeys(data.get(1));
        driver.findElement(addresUserField).sendKeys(data.get(2));
        selectMetroStation(data.get(3));
        driver.findElement(phoneNumberUserField).sendKeys(data.get(4));
        driver.findElement(buttonNext).click();
    }

    // метод выбирает станцию метро
    private void selectMetroStation(String metroStationName) {
        WebElement metroField = driver.findElement(metroInput);
        metroField.click();
        //ожидаем что появился список
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(metroOption));

        List<WebElement> allStations = driver.findElements(metroOption);

        assertFalse(allStations.isEmpty(),"Список станций не загрузился или пуст");

        for (WebElement station : allStations) {
            if (station.getText().equals(metroStationName)) {
                station.click();  // Кликаем на текст станции
                return;
            }
        }
    }



}
