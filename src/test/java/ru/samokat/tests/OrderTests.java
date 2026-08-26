package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.samokat.pages.HomePage;
import ru.samokat.pages.OrderPage;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.Assert.assertTrue;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;

@RunWith(Parameterized.class)
@Epic("Тестирование сервиса Самокат")
@Feature("Оформление заказа")
@Story("Позитивный сценарий в Chrome")
public class OrderTests extends BaseTest {

    private HomePage homePage;
    private OrderPage orderPage;

    // Параметры теста
    private final boolean useTopButton;      // true - верхняя кнопка "Заказать", false - нижняя
    private final String name;
    private final String surname;
    private final String address;
    private final String metro;
    private final String phone;
    private final String date;
    private final String rentalDays;
    private final String color;
    private final String comment;

    public OrderTests(boolean useTopButton, String name, String surname, String address,
                      String metro, String phone, String date, String rentalDays,
                      String color, String comment) {
        this.useTopButton = useTopButton;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.rentalDays = rentalDays;
        this.color = color;
        this.comment = comment;
    }

    /**
     * Два набора данных для тестирования:
     * 1. Верхняя кнопка "Заказать" + Чёрный самокат
     * 2. Нижняя кнопка "Заказать" + Серый самокат
     */
    /**
     * Дата доставки считается от текущего дня: форма не принимает прошедшую дату,
     * а зашитая в код дата рано или поздно протухает.
     */
    private static String deliveryDate() {
        return LocalDate.now().plusDays(1).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    @Parameterized.Parameters(name = "Кнопка: {0}, Клиент: {1} {2}")
    public static Object[][] getOrderData() {
        return new Object[][]{
                {
                        true,                               // верхняя кнопка
                        "Екатерина", "Иванова",             // имя, фамилия
                        "ул. Ткацкая, д. 42, кв. 5",        // адрес
                        "Измайлово",                        // станция метро
                        "+79991234567",                     // телефон
                        deliveryDate(),                     // дата — завтрашний день
                        "сутки",                                  // срок аренды (сутки)
                        "black",                            // цвет (чёрный)
                        "Позвоните за 10 минут"             // комментарий
                },
                {
                        false,                              // нижняя кнопка
                        "Иван", "Петров",                   // имя, фамилия
                        "ул. Шипиловская, д. 10, кв. 2",    // адрес
                        "Орехово",                          // станция метро
                        "+79111234567",                     // телефон
                        deliveryDate(),                     // дата — завтрашний день
                        "семеро суток",                                  // срок аренды (двое суток)
                        "grey",                             // цвет (серый)
                        "Код подъезда 1234"                 // комментарий
                }
        };
    }

    @Before
    public void setUp() {
        // Используем Chrome (там есть баг, который нужно обнаружить)
        initChromeDriver();

        homePage = new HomePage(driver);
        orderPage = new OrderPage(driver);
        homePage.open(HomePage.BASE_URL);

        // Проверяем, что страница загрузилась
        assertTrue("Главная страница не загрузилась", homePage.isHomePageLoaded());
    }

    @Test
    @DisplayName("Оформление заказа через верхнюю и нижнюю кнопки «Заказать» (Chrome)")
    @Description("Сквозной сценарий: обе формы заказа заполняются валидными данными, заказ подтверждается, ожидается сообщение «Заказ оформлен». Два набора данных — верхняя и нижняя кнопка «Заказать»")
    public void positiveOrderFlow() {
        System.out.println("========================================");
        System.out.println("Тест оформления заказа");
        System.out.println("Кнопка: " + (useTopButton ? "Верхняя" : "Нижняя"));
        System.out.println("Клиент: " + name + " " + surname);
        System.out.println("Цвет: " + (color.equals("black") ? "Чёрный" : "Серый"));
        System.out.println("========================================");

        // Шаг 1: Нажать кнопку "Заказать"
        homePage.clickOrderButton(useTopButton);

        // Шаг 2: Заполнить форму заказа
        orderPage.fillCustomerInfo(name, surname, address, metro, phone);
        orderPage.fillRentalInfo(date, rentalDays, color, comment);

        // Шаг 3: Подтвердить заказ и проверить успешное оформление
        boolean isOrderSuccess = orderPage.confirmOrder();
        assertTrue("Заказ должен быть успешно оформлен", isOrderSuccess);

        System.out.println("✅ Тест успешно пройден!");
        System.out.println("========================================");
    }

}
