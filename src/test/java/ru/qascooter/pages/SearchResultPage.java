package ru.qascooter.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import static ru.qascooter.utils.JavaScriptUtils.smoothScrollToElement;

public class SearchResultPage {

    private final WebDriver driver;
    //кнопка заказать в шапке
    private By buttonOrderTop = By.xpath("//div[@class='Header_Nav__AGCXC']/button[text()='Заказать']");
    //кнопка статус заказа
    private By buttonOrderStatus = By.className("Header_Link__1TAG7");
    //кнопка Посмотреть
    private By buttonSearch = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
    //поле ввода номера заказа в хедере
    private By searchOrderField = By.xpath("//input[@class='Input_Input__1iN_Z Track_Input__1g7lq Input_Filled__1rDxs Input_Responsible__1jDKN']");
    //картинка Заказ не найден
    private By notFoundImage = By.xpath("//img[@alt='Not found']");


    public SearchResultPage(WebDriver driver){
        this.driver = driver;
    }

    public void checkOrderWasNotFound(){
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(notFoundImage));
        } catch (org.openqa.selenium.TimeoutException e){
            throw new AssertionError("Не появилась картинка 'Заказ не найден'");
        }

    }

}
