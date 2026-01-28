package ru.qascooter.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import ru.qascooter.enums.Browser;
import ru.qascooter.pages.MainPage;

import ru.qascooter.pages.SearchResultPage;
import ru.qascooter.utils.WebDriverFactory;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;


class MainPageTest extends BaseTest{
    String baseUrl = "https://qa-scooter.praktikum-services.ru/";
    private Browser currentBrowser;


    @ParameterizedTest(name = "Проверка вопроса: {1}")
    @MethodSource("provideAccordionData")
    void testAccordionSection(Browser browser, String questionText, String expectedAnswer){
        System.out.println("Запуск теста в браузере: " + browser);
        driver = WebDriverFactory.createDriver(browser);
        driver.get(baseUrl);

        MainPage mainPage = new MainPage(driver);
        mainPage.verifyAccordionItem(questionText, expectedAnswer);
    }

    @ParameterizedTest
    @EnumSource(Browser.class)
    void testClickLogoScooter_shouldNavigateToHomePage(Browser browser){
        String expectedUrl = "https://qa-scooter.praktikum-services.ru/";
        System.out.println("Запуск теста в браузере: " + browser);
        driver = WebDriverFactory.createDriver(browser);
        driver.get(baseUrl);

        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookiesIfPresent();
        String actualUrl = mainPage.getUrlAfterClickLogoScooter();

        assertEquals(expectedUrl, actualUrl, String.format(
                "После клика на логотип должен быть переход на главную страницу. Текущий URL: %s", actualUrl));
        System.out.println(String.format(
                "Ожидали url: %s \n." +
                "Получили url: %s.", expectedUrl, actualUrl));

    }

    @ParameterizedTest
    @EnumSource(Browser.class)
    void testClickYandexLogo_shouldOpenYandexInNewWindow(Browser browser){
        String expectedUrl = "https://dzen.ru/?yredirect=true";
        System.out.println("Запуск теста в браузере: " + browser);
        driver = WebDriverFactory.createDriver(browser);
        driver.get(baseUrl);

        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookiesIfPresent();
        String actualUrl = mainPage.getUrlAfterClickLogoYa();

        assertEquals(expectedUrl, actualUrl, String.format(
                "После клика на логотип Яндекса должен быть переход на дзен. Текущий URL: %s", actualUrl));
        System.out.println(String.format(
                "Ожидали url: %s \n." +
                        "Получили url: %s.", expectedUrl, actualUrl));
    }

    @ParameterizedTest
    @EnumSource(Browser.class)
    void testClickTrackButton_checkOrderWasNotFound(Browser browser){
        System.out.println("Запуск теста в браузере: " + browser);
        driver = WebDriverFactory.createDriver(browser);
        driver.get(baseUrl);

        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookiesIfPresent();
        mainPage.searchTrackOrder("12345");

        SearchResultPage searchResultPage = new SearchResultPage(driver);
        searchResultPage.checkOrderWasNotFound();
    }

    static Stream<Arguments> provideAccordionData() {
        return Stream.of(
                Arguments.of(Browser.FIREFOX,
                        "Сколько это стоит? И как оплатить?",
                        "Сутки — 400 рублей. Оплата курьеру — наличными или картой."
                ),
                Arguments.of(Browser.FIREFOX,
                        "Хочу сразу несколько самокатов! Так можно?",
                        "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."
                ),
                Arguments.of(Browser.FIREFOX,
                        "Как рассчитывается время аренды?",
                        "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."
                ),
                Arguments.of(Browser.FIREFOX,
                        "Можно ли заказать самокат прямо на сегодня?",
                        "Только начиная с завтрашнего дня. Но скоро станем расторопнее."
                ),
                Arguments.of(Browser.CHROME,
                        "Можно ли продлить заказ или вернуть самокат раньше?",
                        "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."
                ),
                Arguments.of(Browser.CHROME,
                        "Вы привозите зарядку вместе с самокатом?",
                        "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."
                ),
                Arguments.of(Browser.CHROME,
                        "Можно ли отменить заказ?",
                        "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."
                ),
                Arguments.of(Browser.CHROME,
                        "Я жизу за МКАДом, привезёте?",
                        "Да, обязательно. Всем самокатов! И Москве, и Московской области."
                )
        );
    }

}