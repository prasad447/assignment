package com.payment.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    By quantityDropdown = By.name("quantity");
    By buyButton = By.xpath("//input[@value='Buy Now']");


    public HomePage(WebDriver driver) {
        this.driver = driver; // ✅ assign driver
    }

    public void selectQuantity(String qty) {
        driver.findElement(quantityDropdown).sendKeys(qty);
    }

    public void clickBuyNow() {
        driver.findElement(buyButton).click();
    }
}
