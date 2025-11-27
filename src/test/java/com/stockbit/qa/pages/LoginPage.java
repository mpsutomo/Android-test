package com.stockbit.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    
    private AndroidDriver driver;
    private WebDriverWait wait;

    // Locators berdasarkan Resource ID dari XML Checkout -> Login
    private final By usernameFieldBy = By.id("com.saucelabs.mydemoapp.android:id/nameET");
    private final By passwordFieldBy = By.id("com.saucelabs.mydemoapp.android:id/passwordET");
    private final By loginButtonBy = By.id("com.saucelabs.mydemoapp.android:id/loginBtn");
    private final By errorMessageBy = By.id("com.saucelabs.mydemoapp.android:id/errorTV"); // ID Error Message
    
    public LoginPage(AndroidDriver driver) { 
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 30);
    }

    public boolean isLoginPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginButtonBy));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Actions
    // Menggunakan data yang Anda berikan: bod@example.com / 10203040
    public void inputUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameFieldBy)).sendKeys(username);
    }

    public void inputPassword(String password) {
        driver.findElement(passwordFieldBy).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButtonBy).click();
    }
    
    public String getErrorMessageText() {
        return driver.findElement(errorMessageBy).getText();
    }
}