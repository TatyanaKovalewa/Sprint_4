package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import ru.samokat.pages.HomePage;
import static org.junit.Assert.*;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;

@Epic("Тестирование сервиса Самокат")
@Feature("Статус заказа")
@Story("Поиск заказа по номеру")
public class OrderStatusTest extends BaseTest {

    private HomePage homePage;

    @Before
    public void setUp() {
        initChromeDriver();
        homePage = new HomePage(driver);
        homePage.open(HomePage.BASE_URL);

        // Проверяем, что страница загрузилась
        assertTrue("Главная страница не загрузилась", homePage.isHomePageLoaded());
    }

    @Test
    @DisplayName("Несуществующий номер заказа показывает картинку «Такого заказа нет»")
    @Description("Проверка, что при вводе несуществующего номера заказа сервис показывает заглушку вместо статуса")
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
