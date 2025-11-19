package org.example;

import org.openqa.selenium.By;

public class Locators {

    //кнопка Заказать вверху страницы
    static By orderButtonTopPage = By.xpath("//button[text()='Заказать']");

    //кнопка Заказать внизу страницы
    By orderButtonBelowPage = By.xpath("//button[@class='Button_Button__ra12g Button_UltraBig__UU3Lp']");

    //стрелки поля. 8 стрелок всего
    public static final By arrow_1 = By.id("accordion__heading-0");
    public static final By arrow_2 = By.id("accordion__heading-1");
    By arrow3 = By.id("accordion__heading-2");
    By arrow4 = By.id("accordion__heading-3");
    By arrow5 = By.id("accordion__heading-4");
    By arrow6 = By.id("accordion__heading-5");
    By arrow7 = By.id("accordion__heading-6");
    By arrow8 = By.id("accordion__heading-7");

    //Ответ на вопрос 1
    public static final By answer_1 = By.id("accordion__panel-0");
    //Ответ на вопрос 2
    public static final By answer_2  = By.id("accordion__panel-1");

    //Поле Имя
    public static final By nameField = By.xpath("//input[@placeholder='* Имя']");

    // Поле Фамилия
    public static final By surnameField = By.cssSelector("input[placeholder='* Фамилия']");

    //Поле адресс
    public static final By addressField = By.cssSelector("input[placeholder='* Адрес: куда привезти заказ']");

    //Поле станция метро
    public static final By metroStationField = By.cssSelector("input[placeholder='* Станция метро']");

    //Поле телефон
    public static final By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    //Кпопка Далее
    public static final By nextButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    //Поле когда привезти самокат
    public static By deliveryDateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    //Поле срок аренды
    public static By rentalPeriodField = By.xpath("//div[contains(@class, 'Dropdown-placeholder')]");

    //Кнопка Далее при завершении заказа
    public static By orderButtonInForm = By.xpath("//div[contains(@class, 'Order_Content')]//button[text()='Заказать']");

    //Кнопка подтверждение заказа
    public static By confirmYesButton = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and text()='Да']");

    // Заголовок модального окна с текстом "Заказ оформлен"
    public static final By order_modal_header = By.className("Order_ModalHeader__3FDaJ");

    //Текст с номером заказа и инструкцией
    public static final By order_text = By.className("Order_Text__2broi");

    //чек бокс Черный жемчуг
    public static final By checkbox_by_class = By.id("black");

    //Поле комментарий для курьера
    public static final By comment_field = By.xpath("//input[@placeholder='Комментарий для курьера']");

    //Кнопка Заказать внизу страници
    public static final By order_button_bottom = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and text()='Заказать']");

    //Чек бокс серая безысходность
    public static final By grey_checkbox = By.id("grey");


}
