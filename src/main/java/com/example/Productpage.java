package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Productpage {

    WebDriver driver;

    public Productpage(WebDriver driver) {
        this.driver = driver;
    }

    // Add Sauce Labs Backpack to cart
    public void addToCart() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    }
}
