package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import ru.samokat.pages.HomePage;
import static org.junit.Assert.*;

public class LogoScooterTest extends BaseTest {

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
    public void logoScooterClickRedirectsToHomePage() {
        System.out.println("Тест: Клик по логотипу Самокат");

        // Запоминаем URL главной страницы
        String homeUrl = homePage.getCurrentUrl();

        // Переходим на другую страницу
        homePage.clickOrderButton(true);

        // Проверяем, что ушли с главной
        assertNotEquals("Мы перешли на другую страницу", homeUrl, homePage.getCurrentUrl());

        // Нажимаем на логотип
        homePage.clickLogoScooter();

        // Проверяем, что вернулись на главную
        assertEquals("Клик по логотипу вернул на главную страницу",
                homeUrl, homePage.getCurrentUrl());

        System.out.println("✅ Вернулись на главную страницу: " + homePage.getCurrentUrl());
        System.out.println("✅ Тест пройден!");
    }

}
