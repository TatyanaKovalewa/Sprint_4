package ru.samokat.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import io.qameta.allure.Step;

/**
 * Page Object для главной страницы сайта Самокат
 * Содержит все элементы и действия на главной странице
 */

public class HomePage {

    // ============================================================
    // КОНСТАНТЫ
    // ============================================================

    /**
     * Базовый URL главной страницы сервиса Самокат
     */
    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru/";

    // WebDriver для управления браузером
    private final WebDriver driver;

    // ============================================================
    // ЛОКАТОРЫ ВСЕХ ЭЛЕМЕНТОВ НА СТРАНИЦЕ
    // ============================================================

    // ---- Кнопки заказа ----
    // Кнопка "Заказать" в верхней части страницы
    private final By topOrderButton = By.className("Button_Button__ra12g");

    // Кнопка "Заказать" в нижней части страницы
    private final By bottomOrderButton = By.xpath("(//button[text()='Заказать'])[2]");

    // ---- Статус заказа ----
    // Кнопка "Статус заказа"
    private final By orderStatusButton = By.xpath("//button[text()='Статус заказа']");

    // Поле ввода номера заказа
    private final By orderNumberInput = By.xpath("//input[@placeholder='Введите номер заказа']");

    // Кнопка "Go!"
    private final By goButton = By.xpath("//button[text()='Go!']");

    // Картинка "Такого заказа нет"
    private final By notFoundImage = By.className("Track_NotFound__6oaoY");

    // ---- Другие элементы ----
    // Логотип Самокат
    private final By logoScooter = By.className("Header_LogoScooter__3lsAR");

    // Логотип Яндекс
    private final By logoYandex = By.className("Header_LogoYandex__3TSOI");

    // ---- Блок "Вопросы о важном" (FAQ) ----
    // Все вопросы (стрелочки) в аккордеоне
    private final By faqQuestions = By.className("accordion__button");

    // Кнопка «да все привыкли» в баннере cookie
    private final By cookieConfirmButton = By.id("rcc-confirm-button");


    /**
     * Конструктор - получает WebDriver из теста
     */
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // ============================================================
    // ДЕЙСТВИЯ НА СТРАНИЦЕ (МЕТОДЫ)
    // ============================================================

    /**
     * Открыть главную страницу
     * @param url адрес страницы
     */
    @Step("Открыть страницу {url}")
    public void open(String url) {
        System.out.println("Открываем страницу: " + url);
        driver.get(url);
        acceptCookies();
    }

    /**
     * Закрывает баннер cookie. В свежем браузере он перекрывает кнопки страницы,
     * и клики по ним не проходят. Если баннера нет — молча идём дальше.
     */
    @Step("Закрыть баннер cookie")
    public void acceptCookies() {
        List<WebElement> confirmButton = driver.findElements(cookieConfirmButton);
        if (!confirmButton.isEmpty()) {
            System.out.println("Закрываем баннер cookie");
            confirmButton.get(0).click();
        }
    }

    /**
     * Нажать на кнопку "Заказать"
     * @param useTopButton true - верхняя кнопка, false - нижняя
     */
    @Step("Нажать кнопку «Заказать» (верхняя: {useTopButton})")
    public void clickOrderButton(boolean useTopButton) {
        WebElement button;
        if (useTopButton) {
            System.out.println("Нажимаем верхнюю кнопку 'Заказать'");
            button = driver.findElement(topOrderButton);
        } else {
            System.out.println("Нажимаем нижнюю кнопку 'Заказать'");
            button = driver.findElement(bottomOrderButton);
        }
        // Прокручиваем кнопку в центр экрана: выравнивание по верху прячет её
        // под «липкую» шапку сайта, и клик не проходит.
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", button);
        button.click();
    }

    /**
     * Нажать на кнопку "Статус заказа"
     */
    @Step("Нажать кнопку «Статус заказа»")
    public void clickOrderStatusButton() {
        System.out.println("Нажимаем кнопку 'Статус заказа'");
        WebElement logo = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(orderStatusButton));
        logo.click();
    }

    /**
     * Заполнить поле ввода номера заказа
     * @param orderNumber номер заказа
     */
    @Step("Ввести номер заказа: {orderNumber}")
    public void enterOrderNumber(String orderNumber) {
        System.out.println("Вводим номер заказа: " + orderNumber);
        WebElement input = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(orderNumberInput));
        input.clear();
        input.sendKeys(orderNumber);
    }

    /**
     * Нажать на кнопку "Go!"
     */
    @Step("Нажать кнопку «Go!»")
    public void clickGoButton() {
        System.out.println("Нажимаем кнопку 'Go!'");
        WebElement logo = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(goButton));
        logo.click();
    }

    /**
     * Проверить, отображается ли картинка "Такого заказа нет"
     * @return true если картинка отображается
     */
    @Step("Проверить, что показана заглушка «Такого заказа нет»")
    public boolean isNotFoundImageDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(notFoundImage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Нажать на вопрос в блоке FAQ
     * @param questionIndex номер вопроса (начиная с 0)
     */
    @Step("Раскрыть вопрос №{questionIndex} в блоке «Вопросы о важном»")
    public void clickFaqQuestion(int questionIndex) {
        System.out.println("Нажимаем на вопрос №" + (questionIndex + 1));

        // Находим все вопросы и выбираем нужный по индексу
        WebElement question = driver.findElements(faqQuestions).get(questionIndex);

        // Прокручиваем до вопроса
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", question);

        // Нажимаем на вопрос
        question.click();

        // Ждём, пока появится текст ответа
        By answerLocator = getFaqAnswerLocator(questionIndex);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));

        System.out.println("Вопрос раскрыт");
    }

    /**
     * Получить локатор ответа по индексу вопроса
     * @param questionIndex индекс вопроса (0-7)
     * @return локатор ответа
     */
    private By getFaqAnswerLocator(int questionIndex) {
        return By.id("accordion__panel-" + questionIndex);
    }

    /**
     * Получить текст ответа на вопрос
     * @return текст ответа
     */
    @Step("Получить текст ответа на вопрос №{questionIndex}")
    public String getFaqAnswerText(int questionIndex) {
        By answerLocator = getFaqAnswerLocator(questionIndex);
        String answerText = driver.findElement(answerLocator).getText();
        System.out.println("Получен ответ: " + answerText);
        return answerText;
    }

    /**
     * Проверить, загрузилась ли главная страница
     * @return true если логотип отображается
     */
    @Step("Проверить, что главная страница загрузилась")
    public boolean isHomePageLoaded() {
        return driver.findElement(logoScooter).isDisplayed();
    }

    /**
     * Нажать на логотип Самокат
     */
    @Step("Нажать на логотип «Самокат»")
    public void clickLogoScooter() {
        System.out.println("Нажимаем на логотип Самокат");
        WebElement logo = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(logoScooter));
        logo.click();
    }

    /**
     * Нажать на логотип Яндекс
     */
    @Step("Нажать на логотип «Яндекс»")
    public void clickLogoYandex() {
        System.out.println("Нажимаем на логотип Яндекс");
        WebElement logo = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(logoYandex));
        logo.click();
    }

    /**
     * Получить текущий URL страницы
     */
    @Step("Получить текущий URL")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

}
