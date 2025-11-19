package org.example;

import org.example.Locators;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.List;

public class OrderFormPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public OrderFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickOrderButtonTop() {
        driver.findElement(Locators.orderButtonTopPage).click();
    }

    public void enterName(String name) {
        driver.findElement(Locators.nameField).sendKeys(name);
    }

    public void surnameField(String surname) {
        driver.findElement(Locators.surnameField).sendKeys(surname);
    }

    public void addressField(String address) {
        driver.findElement(Locators.addressField).sendKeys(address);
    }

    public void phoneField(String phone) {
        driver.findElement(Locators.phoneField).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(Locators.nextButton).click();
    }

    public void setDeliveryDate(String date) {
        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.deliveryDateField));
        dateField.clear();
        dateField.sendKeys(date);
        dateField.sendKeys(Keys.ENTER); // подтверждаем ввод
    }


    public void selectMetroStation(String stationName) {

        // Кликаем на поле метро
        WebElement metroField = wait.until(ExpectedConditions.elementToBeClickable(Locators.metroStationField));
        metroField.click();

        // Ждем появления списка станций
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("select-search__select")));

        // Ищем станцию с ожиданием
        By stationLocator = By.xpath("//div[text()='" + stationName + "']");
        WebElement station = wait.until(ExpectedConditions.elementToBeClickable(stationLocator));

        // Прокручиваем к станции если нужно
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", station);

        // Ждем немного после прокрутки
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Кликаем
        station.click();
        System.out.println("Станция " + stationName + " выбрана");
    }

    public void clickRentalPeriod() {
        WebElement rentalPeriod = wait.until(ExpectedConditions.elementToBeClickable(Locators.rentalPeriodField));
        rentalPeriod.click();
    }

    public void selectRentalPeriod(String period) {
        // Кликаем на поле чтобы открыть выпадающий список
        clickRentalPeriod();

        // Ждем появления списка
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Выбираем нужный период из списка
        By periodOption = By.xpath("//div[contains(@class, 'Dropdown-option') and text()='" + period + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(periodOption));
        option.click();
    }

    public void clickOrderButtonInForm() {
        WebElement orderBtn = wait.until(ExpectedConditions.elementToBeClickable(Locators.orderButtonInForm));

        // Прокручиваем к кнопке
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", orderBtn);

        // Ждем
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        orderBtn.click();

    }

    public void clickConfirmYesButton() {
        WebElement yesButton = wait.until(ExpectedConditions.elementToBeClickable(Locators.confirmYesButton));
        yesButton.click();

    }

    public boolean checkOrderConfirmationModal() {
        try {
            // Ждем появления модального окна
            WebElement modalHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.order_modal_header));

            // Проверяем что модальное окно отображается
            if (!modalHeader.isDisplayed()) {
                return false;
            }

            // Проверяем текст заголовка
            String headerText = modalHeader.getText();
            if (!headerText.contains("Заказ оформлен")) {
                return false;
            }

            // Получаем текст с номером заказа
            WebElement orderText = driver.findElement(Locators.order_text);
            String orderInfo = orderText.getText();

            // Извлекаем номер заказа
            String orderNumber = orderInfo.replaceAll(".*?(\\d+).*", "$1");

            // Проверяем что номер заказа не пустой
            return !orderNumber.isEmpty();

        } catch (Exception e) {
            return false;
        }
    }

    public void selectBlackCheckbox() {
        WebElement checkbox = driver.findElement(Locators.checkbox_by_class);
        checkbox.click();
    }

    public void enterComment(String comment) {
        WebElement commentField = driver.findElement(Locators.comment_field);
        commentField.sendKeys(comment);
    }

    public void clickOrderButtonBottom() {
        WebElement orderButton = driver.findElement(Locators.order_button_bottom);
        // Прокрутка к элементу
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", orderButton);
        orderButton.click();
    }

    public void selectGreyColor() {
        WebElement greyCheckbox = driver.findElement(Locators.grey_checkbox);
        greyCheckbox.click();
    }

}
