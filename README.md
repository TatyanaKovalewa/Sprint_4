# Samokat Autotests

[![tests](https://github.com/TatyanaKovalewa/samokat-ui-autotests/actions/workflows/tests.yml/badge.svg)](https://github.com/TatyanaKovalewa/samokat-ui-autotests/actions/workflows/tests.yml)
[![Java](https://img.shields.io/badge/Java-11-orange)](https://openjdk.org/projects/jdk/11/)
[![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A)](https://www.selenium.dev/)
[![Allure](https://img.shields.io/badge/Allure-report-FF6A00)](https://tatyanakovalewa.github.io/samokat-ui-autotests/)

Автотесты для сервиса аренды самокатов [qa-scooter.praktikum-services.ru](https://qa-scooter.praktikum-services.ru/)

**20 тестов.** Прогоняются в CI в headless-Chrome и headless-Firefox при каждом пуше, Allure-отчёт публикуется автоматически:

**👉 [Открыть Allure-отчёт](https://tatyanakovalewa.github.io/samokat-ui-autotests/)**

⚠️ **2 теста стабильно падают: оформление заказа не проходит в Chrome, хотя тот же сценарий в Firefox проходит.** Разбор ниже.

---

## 📋 О проекте

Проект содержит автоматизированные UI-тесты для веб-приложения "Самокат" — сервиса аренды самокатов.

Реализован с использованием паттерна Page Object Model (POM).

### Что тестируется:
✅ Позитивные сценарии оформления заказа (Chrome / Firefox)

✅ Блок FAQ с вопросами о важном (8 вопросов)

✅ Переходы по логотипам (Самокат → главная, Яндекс → внешний сайт)

✅ Проверка статуса заказа с неверным номером

✅ Валидация полей формы заказа (5 негативных кейсов)

---

## 🛠️ Стек технологий

| Технология | Версия |
|------------|--------|
| Java | 11 |
| JUnit | 4.13.2 |
| Selenium WebDriver | 4.27.0 |
| WebDriverManager | 5.9.2 |
| Maven | - |

---

## Структура проекта
```
src/
├── main/
│ └── java/
│   └── ru/samokat/pages/
│     ├── HomePage.java # Главная страница
│     └── OrderPage.java # Страница оформления заказа
│
└── test/
  └── java/
    └── ru/samokat/tests/
      ├── BaseTest.java # Базовый класс (инициализация браузера)
      ├── FaqTests.java # Тесты FAQ (8 вопросов)
      ├── LogoScooterTest.java # Тест логотипа Самокат
      ├── LogoYandexTest.java # Тест логотипа Яндекс
      ├── OrderTests.java # Тесты заказа в Chrome
      ├── OrderFirefoxTests.java # Тесты заказа в Firefox
      ├── OrderStatusTest.java # Тест статуса заказа
      └── OrderValidationTests.java # Тесты валидации формы
```

---

## 🚀 Запуск тестов

Все тесты
```bash
mvn clean test
```
Без окна браузера — нужно для CI и машин без графической оболочки
```bash
mvn clean test -Dheadless=true
```
Конкретный класс
```bash
mvn test -Dtest=FaqTests
```
Конкретный тестовый метод
```bash
mvn test -Dtest=OrderTests#positiveOrderFlow
```
Свой путь к Firefox, если он установлен не в стандартное место
```bash
mvn test -Dtest=OrderFirefoxTests -Dfirefox.binary.path="C:\\Program Files\\Mozilla Firefox\\firefox.exe"
```

Отчёт Allure собирается командой `mvn allure:report` в `target/site/allure-maven-plugin/index.html`.

---

## 🧪 Тестовые сценарии

### 1. Заказ самоката (OrderTests / OrderFirefoxTests)

- Два набора данных: верхняя/нижняя кнопка "Заказать"
- Два цвета самоката: чёрный / серый
- Проверка успешного оформления заказа

### 2. FAQ (FaqTests)

- 8 вопросов в блоке "Вопросы о важном"
- Проверка соответствия текста ответов ожидаемым

### 3. Логотипы

- Клик по логотипу "Самокат" → возврат на главную страницу
- Клик по логотипу "Яндекс" → переход на Яндекс/Дзен

### 4. Статус заказа (OrderStatusTest)

- Ввод неверного номера заказа
- Отображение картинки "Такого заказа нет"

### 5. Валидация формы (OrderValidationTests)

- 5 негативных сценариев:
  - Имя с цифрами
  - Фамилия с цифрами
  - Адрес только из цифр
  - Пустая станция метро
  - Телефон с буквами

---

## 🖥️ Браузеры

| Тест | Браузер | Статус |
|------|---------|--------|
| OrderTests | Chrome | ⚠️ Есть баги (для обнаружения) |
| OrderFirefoxTests | Firefox | ✅ Эталонные тесты |

---

## 🐞 Найденный дефект: заказ не оформляется в Chrome

`OrderTests#positiveOrderFlow` (оба набора данных) стабильно падает на последнем шаге: после подтверждения в окне «Хотите оформить заказ?» сообщение «Заказ оформлен» не появляется.

**`OrderFirefoxTests#positiveOrderFlow` проходит тот же сценарий на тех же данных успешно.** Разница только в браузере.

Что проверено при разборе:

| Проверка | Результат |
|----------|-----------|
| Обе формы заказа заполнены | ✅ все поля, включая станцию метро и дату |
| Окно подтверждения открывается | ✅ |
| Кнопка «Да» найдена, видима, активна, в единственном экземпляре | ✅ |
| Клик обычный и через JavaScript | ✅ выполняются без исключений |
| Ошибки в консоли браузера | нет |
| **Сетевые запросы после клика по «Да»** | **ни одного** |

То есть обработчик подтверждения в Chrome не отправляет запрос на создание заказа. Ошибка не в тестах: сценарий, данные и локаторы те же, что в проходящем Firefox-тесте.

Гипотезы, которые проверены и не подтвердились: перекрытие элемента баннером cookie, промах клика мимо кнопки, непринятая React-датапикером дата, устаревшая дата доставки, нехватка времени на ответ сервера (ожидание увеличивалось до 20 секунд).

Оформленный баг-репорт с полным разбором и списком отвергнутых гипотез:
[BUG4 — заказ не оформляется в Chrome](https://github.com/TatyanaKovalewa/TatyanaKovalewa/blob/main/bug-reports/BUG4-zakaz-ne-oformlyaetsya-v-chrome.md)

**Как это учтено в CI.** Тест зафиксирован в [`.github/known-stand-defects.txt`](.github/known-stand-defects.txt), скрипт [`.github/check-known-failures.py`](.github/check-known-failures.py) сверяет с ним каждый прогон: падение из списка сборку не роняет, падение вне списка — роняет. Зелёный бейдж означает «новых проблем нет», при этом дефект не спрятан и продолжает прогоняться.

---

## 📝 Примечания

- Для Firefox указан путь к исполняемому файлу:
```
C:\Users\tanja\AppData\Local\Mozilla Firefox\firefox.exe
```
При необходимости измените в `BaseTest.initFirefoxDriver()`

- WebDriverManager автоматически загружает подходящую версию драйвера.

---

## 📄 Лицензия

Проект создан в образовательных целях в рамках обучения автоматизации тестирования.
