package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ECommerceTest {

    WebDriver driver;
    Loginpage login;
    Productpage product;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        login = new Loginpage(driver);
        product = new Productpage(driver);
    }

    @Test
    public void runTest() throws InterruptedException {

        // 1️⃣ Login
        login.loginAs("standard_user", "secret_sauce");
        Thread.sleep(6000);

        // 2️⃣ Add product to cart
        product.addToCart();
        Thread.sleep(6000);

        System.out.println("Product added to cart successfully.");
          Thread.sleep(6000);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

