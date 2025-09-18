package com.payment.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage {
    WebDriver driver;

    By cardNumber = By.name("card_nmuber");
    By month = By.name("month");
    By year = By.name("year");
    By cvv = By.name("cvv_code");
    By payButton = By.name("submit");


    public PaymentPage(WebDriver driver) {
        this.driver = driver; // ✅ assign driver
    }

    public void enterCardDetails(String number, String monthValue, String yearValue, String cvvValue) {
        driver.findElement(cardNumber).sendKeys(number);
        driver.findElement(month).sendKeys(monthValue);
        driver.findElement(year).sendKeys(yearValue);
        driver.findElement(cvv).sendKeys(cvvValue);
    }

    public void clickPay() {
        driver.findElement(payButton).click();
    }
}
