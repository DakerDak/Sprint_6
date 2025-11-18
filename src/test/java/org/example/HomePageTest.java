package org.example;

import org.example.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomePageTest {
    private WebDriver driver;
    private HomePage homePage;

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    @ParameterizedTest
    @CsvSource({
            "1, 'Сутки — 400 рублей. Оплата курьеру — наличными или картой.'",
            "2, 'Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.'",
            "3, 'Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.'",
            "4, 'Только начиная с завтрашнего дня. Но скоро станем расторопнее.'",
            "5, 'Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.'",
            "6, 'Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.'",
            "7, 'Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.'",
            "8, 'Да, обязательно. Всем самокатов! И Москве, и Московской области.'"

    })
    void testQuestion(int questionNumber, String expectedAnswer) {

        homePage.clickQuestion(questionNumber);
        assertEquals(expectedAnswer, homePage.getAnswerText(questionNumber));
    }



//    @Test
//    public void testHomePage1() {
//        homePage.clickArrow1();
//        String answerText = homePage.getAnswerText1();
//        assertEquals("Сутки — 400 рублей. Оплата курьеру — наличными или картой.", answerText);
//
//    }

//    @Test
//    public void testHomePage2() {
//        homePage.clickArrow2();
//        String answerText = homePage.getAnswerText2();
//        assertEquals("Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.", answerText);
//
//    }

    @AfterEach
    void teardown() {
        if (driver != null) driver.quit();
    }
}

