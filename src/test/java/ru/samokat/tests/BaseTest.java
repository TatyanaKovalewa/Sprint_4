package ru.samokat.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.junit.After;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * Базовый класс для всех тестов.
 * Содержит общую логику инициализации и закрытия браузера.
 * Все тестовые классы будут наследоваться от него.
 */

public class BaseTest {

    // Защищённая переменная - доступна в классах-наследниках
    protected WebDriver driver;

    /**
     * Этот метод выполняется ПОСЛЕ каждого теста, даже если он упал
     */
    @After
    public void tearDown() {
            driver.quit(); // Закрывает браузера
        }

    /**
     * Запускает Google Chrome с автоматической загрузкой драйвера
     */
    protected void initChromeDriver() {
        System.out.println("Запускаем Google Chrome...");
        // WebDriverManager сам скачает подходящую версию ChromeDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Настройки браузера
        driver.manage().window().maximize(); // На весь экран
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Ждать элементы до 5 сек

        System.out.println("Браузер запущен и готов к работе");
    }

    /**
     * Запускает Mozilla Firefox с автоматической загрузкой драйвера
     */
    protected void initFirefoxDriver() {
        System.out.println("Запускаем Mozilla Firefox...");
        WebDriverManager.firefoxdriver().setup();

        //Указываем путь к браузеру
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Users\\tanja\\AppData\\Local\\Mozilla Firefox\\firefox.exe");
        driver = new FirefoxDriver(options);

        // Настройки браузера
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Ждать элементы до 5 сек

        System.out.println("Firefox запущен и готов к работе");
    }
}
