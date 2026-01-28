package ru.qascooter.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import static ru.qascooter.utils.JavaScriptUtils.smoothScrollToElement;

public class MainPage {

    private final WebDriver driver;
    //кнопка заказать в шапке
    private By buttonOrderTop = By.xpath("//div[@class='Header_Nav__AGCXC']/button[text()='Заказать']");
    //кнопка заказать футер
    private By buttonOrderBottom = By.xpath("//div[@class='Home_FinishButton__1_cWm']/button[text()='Заказать']");
    //кнопка подтвердить куки
    private By buttonCooksOk = By.id("rcc-confirm-button");
    //кнопка статус заказа
    private By buttonOrderStatus = By.className("Header_Link__1TAG7");
    //кнопка Go в хедере
    private By buttonGo = By.xpath("//button[@class='Button_Button__ra12g Header_Button__28dPO']");
    //поле ввода номера заказа в хедере
    private By searchOrderHeaderField = By.xpath("//input[@class='Input_Input__1iN_Z Header_Input__xIoUq']");
    //картинка Заказ не найден
    private By notFoundImage = By.xpath("//img[@alt='Not found']");

    //логотип самоката
    private By logoScooter = By.xpath("//img[@alt='Scooter']");
    //логотип Яндекса
    private By logoYa = By.xpath("//img[@alt='Yandex']");


    // Локатор для кнопки аккордеона по тексту (динамический)
    public By getAccordionButtonByText(String questionText) {
        return By.xpath(String.format(
                "//div[@data-accordion-component='AccordionItemButton' and text()='%s']",
                questionText
        ));
    }

    // Локатор для панели по ID
    public By getAccordionPanelById(String panelId) {
        return By.id(panelId);
    }


    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    //метод нажатия на кнопку Заказать
    public void clickButtonOrderTop(){
        driver.findElement(buttonOrderTop).click();
    }

    //метод нажатия на кнопку Заказать
    public void clickButtonOrderBottom() {

        WebElement orderBottom = driver.findElement(buttonOrderBottom);
        smoothScrollToElement(driver, orderBottom);
        orderBottom.click();

    }

    //подтвердить куки
    public void acceptCookiesIfPresent(){
        try {
            WebElement cookieButton = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(buttonCooksOk));
            cookieButton.click();
            System.out.println("Куки согласны");
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("Кнопка куки не появилась в течение 5 секунд - пропускаем шаг");
        }
    }

    public void searchTrackOrder(String numberOrder){
        WebElement buttonOrdStatus = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(buttonOrderStatus));

        buttonOrdStatus.click();
        WebElement searchOrdStatus = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(searchOrderHeaderField));
        searchOrdStatus.sendKeys(numberOrder);
        WebElement elementGo = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(buttonGo));
        elementGo.click();
    }

    public String getUrlAfterClickLogoScooter(){
        try {
            WebElement scooter = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(logoScooter));

            scooter.click();
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new AssertionError("логотип «Самоката» не появилcя в течение 5 секунд");
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return driver.getCurrentUrl();
    }

    public String getUrlAfterClickLogoYa(){
        // Сохраняем текущее окно
        String originalWindow = driver.getWindowHandle();
        int windowsBefore = driver.getWindowHandles().size();
        try {
            WebElement ya = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(logoYa));

            ya.click();
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new AssertionError("логотип «Яндекса» не появился в течение 5 секунд");
        }
        //ждем открытие нового окна
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.numberOfWindowsToBe(windowsBefore + 1));

        // Находим новое окно
        Set<String> allWindows = driver.getWindowHandles();
        String newWindow = allWindows.stream()
                .filter(window -> !window.equals(originalWindow))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Не удалось найти новое окно"));

        // Переключаемся
        driver.switchTo().window(newWindow);

        return driver.getCurrentUrl();
    }

    public void verifyAccordionItem(String questionText, String expectedAnswer) {
        By buttonLocator = getAccordionButtonByText(questionText);
        WebElement questionButton;
        try {
            questionButton = driver.findElement(buttonLocator);
        } catch (NoSuchElementException e) {
            throw new AssertionError(
                    String.format("Не найден выпадающий список по названию '%s'\n", questionText )
            );

        }

        smoothScrollToElement(driver, questionButton);

        // Проверяем начальное состояние и логируем
        System.out.println("Проверяем вопрос: " + questionText);
        String currentState = questionButton.getAttribute("aria-expanded");
        String currentDisabled = questionButton.getAttribute("aria-disabled");
        System.out.println(String.format("Начальное состояние - aria-expanded: %s, aria-disabled: %s", currentState, currentDisabled));

        if (!"true".equals(questionButton.getAttribute("aria-expanded"))) {
            questionButton.click();
            try {
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.attributeToBe(buttonLocator, "aria-expanded", "true"));
            } catch (TimeoutException e) {
                currentState = questionButton.getAttribute("aria-expanded");
                currentDisabled = questionButton.getAttribute("aria-disabled");
                throw new AssertionError(
                        String.format(
                                "Атрибут aria-expanded не стал 'true' в течение 5 секунд после клика на вопрос: '%s'\n " +
                                        "Текущее состояние: aria-expanded='%s', aria-disabled='%s'\n",
                                questionText, currentState, currentDisabled));
            }

        }
        currentState = questionButton.getAttribute("aria-expanded");
        currentDisabled = questionButton.getAttribute("aria-disabled");
        System.out.println(String.format("Состояние после клика - aria-expanded: %s, aria-disabled: %s", currentState, currentDisabled));

        String panelId = questionButton.getAttribute("aria-controls");

        WebElement answerPanel = driver.findElement(getAccordionPanelById(panelId));
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOf(answerPanel));
        } catch (TimeoutException e) {
            throw new AssertionError(String.format("Не раскрылась секция с отвевтом по вопросу '%s'\n", questionText));
        }

        String actualAnswer = answerPanel.getText().trim();
        System.out.println(String.format("Ожидали в раскрывающем списке значение: %s", expectedAnswer));
        System.out.println(String.format("Получили в раскрывающем списке значение: %s", actualAnswer));

        if (!expectedAnswer.equals(actualAnswer)) {
            throw new AssertionError(
                    String.format("Текст ответа не совпадает для вопроса '%s'\n" +
                                    "Ожидалось: %s\n" +
                                    "Фактически: %s",
                            questionText, expectedAnswer, actualAnswer)
            );
        }

        System.out.println("Тест успешен");
    }


}
