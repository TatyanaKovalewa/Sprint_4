package ru.samokat.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import io.qameta.allure.Step;

/**
 * Page Object для страницы оформления заказа
 * Содержит два шага: "Для кого самокат" и "Про аренду"
 */

public class OrderPage {

    private final WebDriver driver;

    // ============================================================
    // ШАГ 1: ФОРМА "ДЛЯ КОГО САМОКАТ"
    // ============================================================

    // Поле ввода имени
    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");

    // Ошибка валидации поля имени
    private final By nameErrorMessage = By.xpath("//div[text()='Введите корректное имя']");

    // Поле ввода фамилии
    private final By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");

    // Ошибка валидации поля фамилии
    private final By surnameErrorMessage = By.xpath("//div[text()='Введите корректную фамилию']");

    // Поле ввода адреса
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    // Ошибка валидации поля адреса
    private final By addressErrorMessage = By.xpath("//div[text()='Введите корректный адрес']");

    // Поле ввода станции метро
    private final By metroInput = By.xpath("//input[@placeholder='* Станция метро']");

    // Ошибка валидации поля станции метро
    private final By metroErrorMessage = By.xpath("//div[text()='Выберите станцию']");

    // Поле ввода телефона
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Ошибка валидации поля телефона
    private final By phoneErrorMessage = By.xpath("//div[text()='Введите корректный номер']");

    // Кнопка "Далее" для перехода ко второму шагу
    private final By nextButton = By.xpath("//button[text()='Далее']");

    // ============================================================
    // ШАГ 2: ФОРМА "ПРО АРЕНДУ"
    // ============================================================

    // Поле выбора даты
    private final By dateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    // Выпадающий список срока аренды
    private final By rentalPeriodDropdown = By.className("Dropdown-control");

    // Чекбокс "Чёрная жемчужина"
    private final By blackColorCheckbox = By.id("black");

    // Чекбокс "Серая безысходность"
    private final By greyColorCheckbox = By.id("grey");

    // Поле для комментария курьеру
    private final By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать" на втором шаге
    private final By orderButton = By.xpath("//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");

    // ============================================================
    // ШАГ 3: ФОРМА "Хотите оформить заказ?"
    // ============================================================

    // Кнопка подтверждения заказа "Да"
    private final By confirmButton = By.xpath("//button[text()='Да']");

    // ============================================================
    // ЭЛЕМЕНТЫ ДЛЯ ПРОВЕРКИ УСПЕШНОГО ЗАКАЗА
    // ============================================================

    // Сообщение об успешном создании заказа
    private final By successMessage = By.xpath("//div[contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // ============================================================
    // МЕТОДЫ ДЛЯ РАБОТЫ С ФОРМОЙ
    // ============================================================

    /**
     * Заполнение первого шага формы - данные клиента
     */
    @Step("Заполнить форму «Для кого самокат»: {name} {surname}, {address}, метро {metro}, {phone}")
    public void fillCustomerInfo(String name, String surname, String address, String metro, String phone) {
        System.out.println("Заполняем форму 'Для кого самокат'");

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(nameInput));

        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(surnameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);

        // Выбор станции метро только если задано значение для этого поля
        if (metro != null && !metro.isEmpty()) {
            driver.findElement(metroInput).sendKeys(metro);
            By metroOption = By.xpath("//div[@class='Order_Text__2broi' and text()='" + metro + "']");
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(metroOption))
                    .click();
        }

        driver.findElement(phoneInput).sendKeys(phone);

        // Прокручиваем до кнопки "Далее" и нажимаем
        WebElement nextBtn = driver.findElement(nextButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextBtn);
        nextBtn.click();

    }

    /**
     * Заполнение второго шага формы - данные об аренде
     */
    @Step("Заполнить форму «Про аренду»: дата {date}, срок {rentalDays}, цвет {color}")
    public void fillRentalInfo(String date, String rentalDays, String color, String comment) {
        System.out.println("Заполняем форму 'Про аренду'");

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(dateInput));

        // Вводим дату, после нажимаем ENTER, чтобы закрыть календарь
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(dateInput).sendKeys(org.openqa.selenium.Keys.ENTER);

        // Выбираем срок аренды (ищем опцию по тексту (например: "сутки", "двое суток", "семеро суток"))
        driver.findElement(rentalPeriodDropdown).click();
        By periodOption = By.xpath("//div[contains(@class, 'Dropdown-option') and text()='" + rentalDays + "']");
        WebElement option = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(periodOption));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

        System.out.println("Выбран срок аренды: " + rentalDays);

        // Выбираем цвет
        if (color.equals("black")) {
            driver.findElement(blackColorCheckbox).click();
        } else if (color.equals("grey")) {
            driver.findElement(greyColorCheckbox).click();
        }

        // Вводим комментарий
        if (comment != null && !comment.isEmpty()) {
            driver.findElement(commentInput).sendKeys(comment);
        }

        // Нажимаем "Заказать"
        WebElement orderBtn = driver.findElement(orderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", orderBtn);
        orderBtn.click();

        System.out.println("Нажимаем кнопку 'Заказать'");
    }

    /**
     * Подтверждение заказа во всплывающем окне
     */
    @Step("Подтвердить заказ в окне «Хотите оформить заказ?»")
    public boolean confirmOrder() {
        System.out.println("Подтверждаем заказ во всплывающем окне");

        // Первое окно: "Хотите оформить заказ?"
        WebElement firstConfirm = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(confirmButton));
        firstConfirm.click();
        System.out.println("Нажали 'Да' в первом окне");

        // Второе окно: "Заказ оформлен"
        // Проверяем, появилось ли сообщение об успешном заказе
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            System.out.println("Заказ успешно оформлен!");
            return true;
        } catch (Exception e) {
            System.out.println("Сообщение об успехе не появилось");
            return false;
        }
    }

    // ============================================================
    // МЕТОДЫ ДЛЯ ПРОВЕРКИ ОШИБОК ВАЛИДАЦИИ
    // ============================================================

    /**
     * Проверить, отображается ли ошибка валидации поля имени
     */
    @Step("Проверить сообщение об ошибке в поле «Имя»")
    public boolean isNameErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(nameErrorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверить, отображается ли ошибка валидации поля фамилии
     */
    @Step("Проверить сообщение об ошибке в поле «Фамилия»")
    public boolean isSurnameErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(surnameErrorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверить, отображается ли ошибка валидации поля адреса
     */
    @Step("Проверить сообщение об ошибке в поле «Адрес»")
    public boolean isAddressErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(addressErrorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверить, отображается ли ошибка валидации поля метро
     */
    @Step("Проверить сообщение об ошибке в поле «Станция метро»")
    public boolean isMetroErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(metroErrorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверить, отображается ли ошибка валидации поля телефона
     */
    @Step("Проверить сообщение об ошибке в поле «Телефон»")
    public boolean isPhoneErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(phoneErrorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
