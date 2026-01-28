package ru.qascooter.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.qascooter.enums.Browser;
import ru.qascooter.pages.MainPage;
import ru.qascooter.pages.OrderFirstPage;
import ru.qascooter.pages.OrderSecondPage;
import ru.qascooter.utils.WebDriverFactory;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

class OrderTest extends BaseTest{
    String baseUrl = "https://qa-scooter.praktikum-services.ru/";
    private Browser currentBrowser;


    @ParameterizedTest
    @MethodSource("provideTestData")
    void testAddNewOrderOnButtonTop(Browser browser, List<String> data){

        System.out.println("Запуск теста в браузере: " + browser);
        driver = WebDriverFactory.createDriver(browser);
        driver.get(baseUrl);

        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookiesIfPresent();
        mainPage.clickButtonOrderTop();

        OrderFirstPage orderFirstPage = new OrderFirstPage(driver);
        orderFirstPage.setOrderFieldFirstPage(data);

        OrderSecondPage orderSecondPage = new OrderSecondPage(driver);
        orderSecondPage.setOrderFieldSecondPage(data);
        orderSecondPage.confirmOrder();
    }

    @ParameterizedTest
    @MethodSource("provideTestData")
    void testAddNewOrderOnButtonBottom(Browser browser,List<String> data){

        System.out.println("Запуск теста в браузере: " + browser);
        driver = WebDriverFactory.createDriver(browser);
        driver.get("https://qa-scooter.praktikum-services.ru/");

        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookiesIfPresent();
        mainPage.clickButtonOrderBottom();

        OrderFirstPage orderFirstPage = new OrderFirstPage(driver);
        orderFirstPage.setOrderFieldFirstPage(data);

        OrderSecondPage orderSecondPage = new OrderSecondPage(driver);
        orderSecondPage.setOrderFieldSecondPage(data);
        orderSecondPage.confirmOrder();
    }


    static Stream<Arguments> provideTestData() {
        // [0]=name, [1]=surname, [2]=address, [3]=metro, [4]=phone,
        // [5]=date, [6]=period, [7]=color, [8]=comment
        List<String> dataFirst = Arrays.asList(
                "Денис", "Петров", "Москва", "Домодедовская", "89154747145",
                "30.02.2026", "семеро суток", "grey", "Поторопись бро!"
        );

        List<String> dataSecond = Arrays.asList(
                "Анна", "Иванова", "Москва", "Лихоборы", "89211234567",
                "15.03.2026", "сутки", "black", "Позвонить за час"
        );

        List<String> dataThree = Arrays.asList(
                "Артемий", "Лебедев", "Москва", "Технопарк", "89211234567",
                "15.03.2026", "сутки", null, null
        );

        return Stream.of(
                Arguments.of(Browser.CHROME,  dataFirst),
                Arguments.of(Browser.CHROME,  dataSecond),
                Arguments.of(Browser.CHROME,  dataThree),
                Arguments.of(Browser.FIREFOX, dataFirst),
                Arguments.of(Browser.FIREFOX, dataSecond),
                Arguments.of(Browser.FIREFOX, dataThree)
        );
    }

}