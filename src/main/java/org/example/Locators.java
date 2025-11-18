package org.example;

import org.openqa.selenium.By;

public class Locators {
    //кнопка Заказать вверху страницы
    By orderButtonTopPage = By.xpath("//button[text()='Заказать']");

    //кнопка Заказать внизу страницы
    By orderButtonBelowPage = By.xpath("//button[@class='Button_Button__ra12g Button_UltraBig__UU3Lp']");

    //стрелки
    public static final By ARROW_1 = By.id("accordion__heading-0");
    public static final By ARROW_2 = By.id("accordion__heading-1");
    By arrow3 = By.id("accordion__heading-10");
    By arrow4 = By.id("accordion__heading-11");
    By arrow5 = By.id("accordion__heading-12");
    By arrow6 = By.id("accordion__heading-13");
    By arrow7 = By.id("accordion__heading-14");
    By arrow8 = By.id("accordion__heading-15");
    //ответ на вопрос 1
    public static final By ANSWER_1 = By.id("accordion__panel-0");
    public static final By ANSWER_2 = By.id("accordion__panel-1");

    //Поле Имя
    By nameField = By.xpath("//input[@placeholder='* Имя']");

    // Поле Фамилия
    By surnameField = By.cssSelector("input[placeholder='* Фамилия']");

    //Поле адресс
    By addressField = By.cssSelector("input[placeholder='* Адрес: куда привезти заказ']");

    //Поле станция метро
    By metroStationField = By.cssSelector("input[placeholder='* Станция метро']");

    //станция метро Комсомольская
    By komsomolskaya = By.xpath("//input[@value='Комсомольская']");

    //Поле телефон
    By phoneField = By.cssSelector("input.Input_Input__1iN_Z.Input_Error__1Tx5d.Input_Responsible__1jDKN");

    //Кпопка Далее
    By nextButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
}
