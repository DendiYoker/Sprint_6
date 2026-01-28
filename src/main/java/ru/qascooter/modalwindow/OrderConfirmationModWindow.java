package ru.qascooter.modalwindow;

import org.openqa.selenium.By;

public class OrderConfirmationModWindow {

    public By headerModalWindow = By.className("Order_Modal__YZ-d3");
    public By buttonYes = By.xpath("//div[@class='Order_Modal__YZ-d3']//button[text()='Да']");
    public By buttonNo = By.xpath("//div[@class='Order_Modal__YZ-d3']//button[text()='Нет']");
    public By successfulOrderStatus = By.xpath("//div[@class='Order_ModalHeader__3FDaJ' and text()='Заказ оформлен']");
    public By numberOrder = By.xpath("//div[contains(@class, 'Order_Text__2broi')]");
}
