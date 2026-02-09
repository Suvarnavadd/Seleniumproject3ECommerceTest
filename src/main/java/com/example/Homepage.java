package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {

    WebDriver driver;

    // SauceDemo inventory page elements
    By addBackpackToCart = By.id("add-to-cart-sauce-labs-backpack");
    By cartIcon = By.id("shopping_cart_container");

    public Homepage(WebDriver driver) {
        this.driver = driver;
    }

    // Add a product to cart
    public void addProductToCart() {
        driver.findElement(addBackpackToCart).click();
    }

    // Open cart page
    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
}
