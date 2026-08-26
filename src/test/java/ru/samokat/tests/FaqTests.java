package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.samokat.pages.HomePage;
import static org.junit.Assert.*;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;

@RunWith(Parameterized.class)
@Epic("Тестирование сервиса Самокат")
@Feature("Главная страница")
@Story("Блок «Вопросы о важном»")
public class FaqTests extends BaseTest {

    private HomePage homePage;

    // Поля для хранения параметров текущего теста
    private final int questionIndex;
    private final String expectedAnswerText;

    /**
     * Конструктор - получает параметры для каждого запуска теста
     */
    public FaqTests(int questionIndex, String expectedAnswerText) {
        this.questionIndex = questionIndex;
        this.expectedAnswerText = expectedAnswerText;
    }

    /**
     * Метод, который предоставляет данные для тестов
     * Аннотация @Parameterized.Parameters говорит JUnit, откуда брать данные
     * name = "Вопрос {0}" — будет отображать номер вопроса в отчёте
     */
    @Parameterized.Parameters(name = "Вопрос {0}")
    public static Object[][] getQuestionData() {
        return new Object[][]{
                // Вопрос 0 (первый) - Сколько это стоит? И как оплатить?
                {0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},

                // Вопрос 1 - Хочу сразу несколько самокатов! Так можно?
                {1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},

                // Вопрос 2 - Как рассчитывается время аренды?
                {2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},

                // Вопрос 3 - Можно ли заказать самокат прямо на сегодня?
                {3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},

                // Вопрос 4 - Можно ли продлить заказ или вернуть самокат раньше?
                {4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},

                // Вопрос 5 - Вы привозите зарядку вместе с самокатом?
                {5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},

                // Вопрос 6 - Можно ли отменить заказ?
                {6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},

                // Вопрос 7 - Я живу за МКАДом, вы привезёте?
                {7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."}
        };
    }

    /**
     * Настройка перед каждым тестом
     * Выполняется перед каждым запуском параметризованного теста
     */
    @Before
    public void setUp() {
        initChromeDriver();
        homePage = new HomePage(driver);
        homePage.open(HomePage.BASE_URL);

        // Проверяем, что страница загрузилась
        assertTrue("Главная страница не загрузилась", homePage.isHomePageLoaded());
    }

    /**
     * Тест проверки вопроса в FAQ
     * Будет запущен 8 раз - по разу для каждого набора данных
     */
    @Test
    @DisplayName("Ответ на вопрос из блока «Вопросы о важном» соответствует ожидаемому")
    @Description("Проверка всех 8 вопросов аккордеона: после клика по вопросу раскрывается ответ с ожидаемым текстом")
    public void faqQuestionShouldShowCorrectAnswer() {
        System.out.println("========================================");
        System.out.println("Проверяем вопрос №" + (questionIndex + 1));

        // Шаг 1: Нажимаем на вопрос
        homePage.clickFaqQuestion(questionIndex);

        // Шаг 2: Получаем текст ответа
        String actualAnswer = homePage.getFaqAnswerText(questionIndex);

        // Шаг 3: Проверяем, что ответ содержит ожидаемый текст
        assertTrue(
                "Ответ на вопрос " + (questionIndex + 1) + " не содержит ожидаемый текст\n" +
                        "Ожидалось: " + expectedAnswerText + "\n" +
                        "Получено: " + actualAnswer,
                actualAnswer.contains(expectedAnswerText)
        );

        System.out.println("✅ Вопрос " + (questionIndex + 1) + " проверен успешно!");
        System.out.println("========================================");
    }
}
