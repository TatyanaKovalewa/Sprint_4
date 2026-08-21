package ru.samokat.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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
        ChromeOptions options = new ChromeOptions();
        if (isHeadless()) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
        }
        driver = new ChromeDriver(options);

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

        // Путь к браузеру задаётся снаружи, чтобы проект не был привязан к конкретной машине:
        // mvn test -Dfirefox.binary.path="C:\\Program Files\\Mozilla Firefox\\firefox.exe"
        FirefoxOptions options = new FirefoxOptions();
        String binaryPath = System.getProperty("firefox.binary.path");
        if (binaryPath != null && !binaryPath.isEmpty()) {
            options.setBinary(binaryPath);
        }
        if (isHeadless()) {
            options.addArguments("-headless");
            options.addArguments("--width=1920");
            options.addArguments("--height=1080");
        }
        driver = new FirefoxDriver(options);

        // Настройки браузера
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Ждать элементы до 5 сек

        System.out.println("Firefox запущен и готов к работе");
    }

    /**
     * Запуск без окна браузера. Включается флагом -Dheadless=true — нужен для прогона в CI,
     * где нет графической оболочки.
     */
    protected boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
}
