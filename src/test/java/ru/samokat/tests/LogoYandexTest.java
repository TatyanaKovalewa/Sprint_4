package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import ru.samokat.pages.HomePage;
import static org.junit.Assert.*;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LogoYandexTest extends BaseTest {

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
    public void logoYandexClickRedirectsToYandex() {
        System.out.println("Тест: Клик по логотипу Яндекс");

        // Сохраняем текущую вкладку
        String originalWindow = driver.getWindowHandle();

        // Нажимаем на логотип Яндекс
        homePage.clickLogoYandex();
        System.out.println("Клик по логотипу Яндекса выполнен");

        // Ждём появления новой вкладки
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.numberOfWindowsToBe(2));

        // Переключаемся на новую вкладку
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        // Получаем URL новой вкладки
        String newUrl = driver.getCurrentUrl();
        System.out.println("Перешли на: " + newUrl);

        assertNotNull("URL не должен быть null", newUrl);
        assertTrue("Должны перейти на Яндекс", newUrl.contains("yandex") || newUrl.contains("ya.ru") || newUrl.contains("dzen.ru"));

        System.out.println("✅ Тест пройден!");
    }
}

