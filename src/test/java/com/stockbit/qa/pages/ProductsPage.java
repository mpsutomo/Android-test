package com.stockbit.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
    private AndroidDriver driver;
    private WebDriverWait wait;


    private final By productsTitleBy = By.xpath("//android.widget.TextView[@text='Products']");
    private final By cartIconBy = By.id("com.saucelabs.mydemoapp.android:id/cartRL");

    private final By addToCartButtonBy = By.xpath("//android.widget.ImageView[@content-desc=\"Sauce Lab Back Packs\"]\n" + //
                ""); 

    public ProductsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 30); // Long timeout (detik)
    }

    public boolean isProductsTitleDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productsTitleBy));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAddToCart() {
        // Klik tombol Add To Cart untuk item pertama yang terlihat
        driver.findElement(addToCartButtonBy).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButtonBy)).click();
    }
    
    public void clickCartIcon() {
        driver.findElement(cartIconBy).click();
    }
}