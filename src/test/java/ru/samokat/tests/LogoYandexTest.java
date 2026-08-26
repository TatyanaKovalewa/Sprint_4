package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import ru.samokat.pages.HomePage;
import static org.junit.Assert.*;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;

@Epic("Тестирование сервиса Самокат")
@Feature("Главная страница")
@Story("Логотипы в шапке")
public class LogoYandexTest extends BaseTest {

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
    @DisplayName("Клик по логотипу «Яндекс» открывает главную страницу Яндекса в новой вкладке")
    @Description("Проверка, что клик по логотипу «Яндекс» открывает новую вкладку с доменом Яндекса")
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

