package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickQuestion(int questionNumber) {
        // ID начинаются с 0: вопрос1=0, вопрос2=1, вопрос3=2 и т.д.
        By questionLocator = By.id("accordion__heading-" + (questionNumber - 1));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(questionLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    // Универсальный метод для получения ответа
    public String getAnswerText(int questionNumber) {
        By answerLocator = By.id("accordion__panel-" + (questionNumber - 1));
        WebElement answer = wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        return answer.getText();
    }

    public void clickArrow1() {

        // Поиск и клик по первому вопросу
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(Locators.arrow_1));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    public void clickArrow2() {

        // Поиск и клик по первому вопросу
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(Locators.arrow_2));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    public String getAnswerText1() {
        // Получаем текст ответа
        WebElement answer = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.answer_1));
        return answer.getText();
    }

    public String getAnswerText2() {
        // Получаем текст ответа
        WebElement answer = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.answer_2));
        return answer.getText();
    }
}
