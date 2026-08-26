package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.samokat.pages.HomePage;
import ru.samokat.pages.OrderPage;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;

@RunWith(Parameterized.class)
@Epic("Тестирование сервиса Самокат")
@Feature("Оформление заказа")
@Story("Валидация полей формы")
public class OrderValidationTests extends BaseTest {

    private HomePage homePage;
    private OrderPage orderPage;

    // Параметры теста
    private final String testName;
    private final String testSurname;
    private final String testAddress;
    private final String testMetro;
    private final String testPhone;
    private final String expectedErrorField;
    private final String expectedErrorMessage;

    public OrderValidationTests(String testName, String testSurname, String testAddress,
                                String testMetro, String testPhone,
                                String expectedErrorField, String expectedErrorMessage) {
        this.testName = testName;
        this.testSurname = testSurname;
        this.testAddress = testAddress;
        this.testMetro = testMetro;
        this.testPhone = testPhone;
        this.expectedErrorField = expectedErrorField;
        this.expectedErrorMessage = expectedErrorMessage;
    }

    @Parameterized.Parameters(name = "Ошибка в поле: {5}")
    public static Collection<Object[]> getTestData() {
        return Arrays.asList(new Object[][]{

                // Имя с цифрами
                {"Анна123", "Иванова", "ул. Ленина, 10", "Измайлово", "+79991234567", "имя", "Введите корректное имя"},

                // Фамилия с цифрами
                {"Анна", "Иванова123", "ул. Ленина, 10", "Измайлово", "+79991234567", "фамилия", "Введите корректную фамилию"},

                // Адрес только с цифрами
                {"Анна", "Иванова", "123", "Измайлово", "+79991234567", "адрес", "Введите корректный адрес"},

                // Пустая станция метро
                {"Анна", "Иванова", "ул. Ленина, 10", "", "+79991234567", "метро", "Выберите станцию"},

                // Неверный телефон (буквы)
                {"Анна", "Иванова", "ул. Ленина, 10", "Измайлово", "abcd", "телефон", "Введите корректный номер"},
        });
    }

    @Before
    public void setUp() {
        initChromeDriver();
        homePage = new HomePage(driver);
        orderPage = new OrderPage(driver);
        homePage.open(HomePage.BASE_URL);

        // Проверяем, что страница загрузилась
        assertTrue("Главная страница не загрузилась", homePage.isHomePageLoaded());

        // Нажимаем на кнопку "Заказать"
        homePage.clickOrderButton(true);
    }

    @Test
    @DisplayName("Ошибка валидации при некорректном значении обязательного поля формы заказа")
    @Description("Проверка сообщений об ошибке для полей имя, фамилия, адрес, метро и телефон при некорректных значениях")
    public void validationErrorAppearsAfterFillAndNext() {
        System.out.println("========================================");
        System.out.println("Тест: Проверка валидации полей заказа");
        System.out.println("Ожидаемая ошибка в поле: " + expectedErrorField);
        System.out.println("Ожидаемое сообщение: " + expectedErrorMessage);
        System.out.println("Данные:");
        System.out.println("  Имя: '" + testName + "'");
        System.out.println("  Фамилия: '" + testSurname + "'");
        System.out.println("  Адрес: '" + testAddress + "'");
        System.out.println("  Метро: '" + testMetro + "'");
        System.out.println("  Телефон: '" + testPhone + "'");
        System.out.println("========================================");

        // Заполняем форму
        orderPage.fillCustomerInfo(testName, testSurname, testAddress, testMetro, testPhone);

        // Проверяем ошибку в зависимости от ожидаемого поля
        switch (expectedErrorField) {
            case "имя":
                assertTrue("Должна появиться ошибка: " + expectedErrorMessage,
                        orderPage.isNameErrorDisplayed());
                break;
            case "фамилия":
                assertTrue("Должна появиться ошибка: " + expectedErrorMessage,
                        orderPage.isSurnameErrorDisplayed());
                break;
            case "адрес":
                assertTrue("Должна появиться ошибка: " + expectedErrorMessage,
                        orderPage.isAddressErrorDisplayed());
                break;
            case "метро":
                assertTrue("Должна появиться ошибка: " + expectedErrorMessage,
                        orderPage.isMetroErrorDisplayed());
                break;
            case "телефон":
                assertTrue("Должна появиться ошибка: " + expectedErrorMessage,
                        orderPage.isPhoneErrorDisplayed());
                break;
            default:
                fail("Неизвестное поле: " + expectedErrorField);
        }

        System.out.println("✅ Тест пройден! Ошибка '" + expectedErrorMessage + "' отображается");
        System.out.println("========================================");
    }

}
