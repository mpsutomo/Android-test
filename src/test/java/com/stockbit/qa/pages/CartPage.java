package com.stockbit.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    private final By checkoutButtonBy = By.id("com.saucelabs.mydemoapp.android:id/checkoutBt");
    private final By cartItemCountBy = By.xpath("//*[@content-desc='Displays number of items in your cart']"); // Counter di header

    public CartPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 30);
    }
    
    public void clickCheckout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButtonBy)).click();
    }

    public String getCartCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemCountBy)).getText();
    
    }
}