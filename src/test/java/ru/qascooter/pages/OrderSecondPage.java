package ru.qascooter.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.qascooter.modalwindow.OrderConfirmationModWindow;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderSecondPage {

    private WebDriver driver;

    //модальное окно подтверждения заказа
    private OrderConfirmationModWindow orderConfirmationModWindow;

    //кнопка назад
    private By buttonBack = By.xpath("//button[text()='Назад']");
    //кнопка Заказать
    private By buttonOrder = By.xpath("//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    //кнопка Посмотреть статус заказа
    private By buttonViewStatusOrder = By.xpath("//div[@class='Order_NextButton__1_rCA']/button[text()='Посмотреть статус']");

    //поле дата доставки
    private By dateDeliverBikeField = By.xpath(".//input[contains(@placeholder, 'Когда привезти самока')]");
    //поле срок аренды
    private By rentalPeriodField = By.className("Dropdown-placeholder");
    private By rentalPeriodDropdownOptions = By.xpath(".//div[@class='Dropdown-option']");
    //чекбокс выбора самоката
    private By colorGreyCheckbox= By.id("grey");
    private By colorBlackCheckbox = By.id("black");
    //поле Комментарий для курьера
    private By commentForCourierField= By.xpath(".//input[contains(@placeholder, 'Комментарий для курьера')]");



    public OrderSecondPage(WebDriver driver){
        this.driver = driver;
        this.orderConfirmationModWindow = new OrderConfirmationModWindow();
    }

    //метод заполнения полей 2 страница
    public void setOrderFieldSecondPage(List<String> data){
        setDateDelivery(data.get(5));
        selectRentalPeriod(data.get(6));

        String color = data.get(7);
        if (color != null) {
            if ("black".equalsIgnoreCase(color)) {
                driver.findElement(colorBlackCheckbox).click();
            } else if ("grey".equalsIgnoreCase(color)) {
                driver.findElement(colorGreyCheckbox).click();
            }
        }

        String comment = data.get(8);
        if (comment != null) {
            driver.findElement(commentForCourierField).sendKeys(comment);
        }
        driver.findElement(buttonOrder).click();
    }

    //подтвердить заказ
    public void confirmOrder(){
        WebElement headerWindow = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.presenceOfElementLocated(orderConfirmationModWindow.headerModalWindow));
        assertTrue(headerWindow.isDisplayed(),"Не открылось модальное окно");

        try {
            WebElement buttonYes = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(
                            orderConfirmationModWindow.buttonYes));
            buttonYes.click();

            WebElement confirmationStatus =  new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.presenceOfElementLocated(orderConfirmationModWindow.successfulOrderStatus));

            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until((WebDriver d) -> {
                        String text = confirmationStatus.getText();
                        return isOrderCorrectStatus(text);
                    });

            Map<String, String> statusAndNumberOrder = getStatusAndNumerOrder(confirmationStatus.getText());

            System.out.printf("Статус заказа: %s%n", statusAndNumberOrder.get("status"));
            System.out.printf("Номер заказа: %s%n", statusAndNumberOrder.get("number"));

        } catch (TimeoutException e) {
            throw new AssertionError("Ошбика при офорлении заказа", e);
        }

    }

    public void cancelOrder(){
        WebElement headerWindow = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(orderConfirmationModWindow.headerModalWindow));
        assertTrue(headerWindow.isDisplayed(),"Не открылось модальное окно");
        WebElement no = driver.findElement(orderConfirmationModWindow.buttonYes);
        no.click();
    }

    public boolean isOrderCorrectStatus(String text){
        return text.contains("Номер заказа:") &&
                text.matches("(?s).*Номер заказа:\\s*\\d+.*");
    }

    public Map<String, String> getStatusAndNumerOrder(String fullText) {
        Map<String, String> result = new HashMap<>();
        // Извлекаем данные
        String[] lines = fullText.split("\n");
        String status = lines[0].trim();

        String number = "не найден";
        if (lines.length > 1 && lines[1].contains("Номер заказа:")) {
            String numberPart = lines[1].split("Номер заказа:")[1].trim();
            number = numberPart.split("\\.")[0].trim();
        }
        // Помещаем результаты в Map
        result.put("status", status);
        result.put("number", number);

        return result;
    }


    //клик по полю Срок аренды и выбора значения
    private void selectRentalPeriod(String rentalPeriodValue) {
        WebElement dateInput = driver.findElement(rentalPeriodField);
        dateInput.click();
        List<WebElement> rentalPeriodAll = driver.findElements(rentalPeriodDropdownOptions);

        assertFalse(rentalPeriodAll.isEmpty(),
                "Список сроков аренды не загрузился или пуст");

        for (WebElement rentalPeriod : rentalPeriodAll) {
            if (rentalPeriod.getText().equals(rentalPeriodValue)) {
                rentalPeriod.click();
                return;
            }
        }
    }

    private void setDateDelivery(String date) {
            WebElement dateInput = driver.findElement(dateDeliverBikeField);
            dateInput.click();
            dateInput.clear();
            dateInput.sendKeys(date);
            dateInput.sendKeys(Keys.ENTER);
    }

}
