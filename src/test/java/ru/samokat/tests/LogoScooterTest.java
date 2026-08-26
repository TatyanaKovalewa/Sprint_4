package ru.samokat.tests;

import org.junit.Before;
import org.junit.Test;
import ru.samokat.pages.HomePage;
import static org.junit.Assert.*;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;

@Epic("Тестирование сервиса Самокат")
@Feature("Главная страница")
@Story("Логотипы в шапке")
public class LogoScooterTest extends BaseTest {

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
    @DisplayName("Клик по логотипу «Самокат» возвращает на главную страницу")
    @Description("Проверка, что с внутренней страницы заказа клик по логотипу «Самокат» возвращает пользователя на главную")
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
