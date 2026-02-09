package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

    WebDriver driver;

    // ✅ Correct SauceDemo locators
By usernameField = By.id("user-name");  // ✅ correct
By passwordField = By.id("password");
By loginButton = By.id("login-button");


    public Loginpage(WebDriver driver) {
        this.driver = driver;
    }

    public void loginAs(String username, String password) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }
}
