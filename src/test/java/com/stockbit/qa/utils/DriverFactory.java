package com.stockbit.qa.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit; 

public class DriverFactory {
    
    private static ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

    // Tentukan jalur file APK menggunakan path absolut atau relative project root
    // ASUMSI: File APK bernama mda-1.0.15.apk
    private static final String APP_PATH = System.getProperty("user.home") + "/Documents/Android-test/app/mda-1.0.13-15.apk"; 

    public static AndroidDriver setupDriver() {
        if (driverThreadLocal.get() == null) {
            try {
                URL appiumServerURL = new URL("http://127.0.0.1:4723/"); 

                DesiredCapabilities capabilities = new DesiredCapabilities();
                
                capabilities.setCapability("platformName", "Android");
                capabilities.setCapability("automationName", "UiAutomator2"); 
                capabilities.setCapability("deviceName", "emulator-5554"); // ID ADB harus benar!
                
                // =========================================================
                // PERBAIKAN FINAL: MENGGUNAKAN JALUR APK UNTUK INSTALASI ULANG
                // =========================================================
                capabilities.setCapability("app", APP_PATH); // Appium akan menginstal/menginstal ulang APK
                
                // Karena kita menggunakan 'app', kita tidak perlu appPackage dan appActivity,
                // TETAPI Appium tetap butuh Activity yang benar untuk DITUNGGU (appWaitActivity)
                capabilities.setCapability("appWaitActivity", "com.saucelabs.mydemoapp.android.view.activities.MainActivity");

                // Reset session agar instalasi ulang terjadi dan izin diatur ulang (mengatasi SecurityException)
                capabilities.setCapability("fullReset", true); 
                capabilities.setCapability("noReset", false); 
                capabilities.setCapability("appium:uiautomator2ServerLaunchTimeout", 60000);
                // Optional: Memperpanjang timeout sesi dan instalasi
                capabilities.setCapability("newCommandTimeout", 120); 
                capabilities.setCapability("androidInstallTimeout", 90000);
                
                // =========================================================

                AndroidDriver driver = new AndroidDriver(appiumServerURL, capabilities);
                
                driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
                
                driverThreadLocal.set(driver);
            } catch (MalformedURLException e) {
                System.err.println("URL Appium Server salah: " + e.getMessage());
                throw new RuntimeException("Gagal menginisialisasi driver.", e);
            }
        }
        return driverThreadLocal.get();
    }

    public static void tearDown() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}