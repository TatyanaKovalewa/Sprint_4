package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import ru.samokat.pages.HomePage;
import static org.junit.Assert.*;

public class OrderStatusTest extends BaseTest {

    private HomePage homePage;

    @Before
    public void setUp() {
        initChromeDriver();
        homePage = new HomePage(driver);
        homePage.open("https://qa-scooter.praktikum-services.ru/");

        // Проверяем, что страница загрузилась
        assertTrue("Главная страница не загрузилась", homePage.isHomePageLoaded());
    }

    @Test
    public void incorrectOrderNumberShowsNotFoundImage() {
        System.out.println("========================================");
        System.out.println("Тест: Проверка статуса заказа с неверным номером");
        System.out.println("========================================");

        // Шаг 1: Нажимаем на кнопку "Статус заказа"
        homePage.clickOrderStatusButton();

        // Шаг 2: Вводим неверный номер заказа
        homePage.enterOrderNumber("1234567890");
        System.out.println("Введён неверный номер заказа");

        // Шаг 3: Нажимаем на кнопку "Go!"
        homePage.clickGoButton();

        // Шаг 4: Проверяем, что картинка отображается
        assertTrue("Должна отображаться картинка 'Такого заказа нет'",
                homePage.isNotFoundImageDisplayed());

        System.out.println("✅ Тест пройден! Картинка 'Такого заказа нет' отображается");
        System.out.println("========================================");
    }
}
