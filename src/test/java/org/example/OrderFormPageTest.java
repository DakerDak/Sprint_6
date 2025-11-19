package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxBinary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderFormPageTest {
    private WebDriver driver;
    private OrderFormPage orderFormPage;

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    void testOrderingScooterTopOrderButton
            (String browser) {
        setupBrowser(browser);


            orderFormPage.clickOrderButtonTop();
            orderFormPage.enterName("Иван");
            orderFormPage.surnameField("Крит");
            orderFormPage.addressField("г.Москва, ул.Попова, 10");
            orderFormPage.selectMetroStation("Сокольники");
            orderFormPage.phoneField("12345678900");
            orderFormPage.clickNextButton();
            orderFormPage.setDeliveryDate("25.11.2025");
            orderFormPage.selectRentalPeriod("трое суток");
            orderFormPage.selectGreyColor();
            orderFormPage.enterComment("Домофона нет");
            orderFormPage.clickOrderButtonInForm();
            orderFormPage.clickConfirmYesButton();

            boolean isOrderConfirmed = orderFormPage.checkOrderConfirmationModal();
            assertTrue(isOrderConfirmed);


    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    void testOrderScooterBottomOrderButton(String browser) {
        setupBrowser(browser);


            orderFormPage.clickOrderButtonBottom();
            orderFormPage.enterName("Екатерина");
            orderFormPage.surnameField("Румянцева");
            orderFormPage.addressField("г.Санкт-Петербург, ул.Ким, 10");
            orderFormPage.selectMetroStation("Динамо");
            orderFormPage.phoneField("85235678911");
            orderFormPage.clickNextButton();
            orderFormPage.setDeliveryDate("01.01.2026");
            orderFormPage.selectRentalPeriod("двое суток");
            orderFormPage.selectBlackCheckbox();
            orderFormPage.enterComment("Позвонить заранее");
            orderFormPage.clickOrderButtonInForm();
            orderFormPage.clickConfirmYesButton();

            boolean isOrderConfirmed = orderFormPage.checkOrderConfirmationModal();
            assertTrue(isOrderConfirmed);


    }

    private void setupBrowser(String browser) {
        if ("firefox".equalsIgnoreCase(browser)) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            options.setBinary("C:\\Users\\Paskal.NK\\AppData\\Local\\Mozilla Firefox\\firefox.exe");
            driver = new FirefoxDriver(options);
            System.out.println("Запуск в Firefox");
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            System.out.println("Запуск в Chrome");
        }

        driver.manage().window().maximize();
        orderFormPage = new OrderFormPage(driver);
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    @AfterEach
    void teardown() {
        if (driver != null) driver.quit();
    }
}
