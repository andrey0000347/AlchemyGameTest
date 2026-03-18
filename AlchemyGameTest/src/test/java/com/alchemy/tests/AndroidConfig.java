package com.alchemy.tests;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.URL;

public class AndroidConfig {

    protected AndroidDriver driver;

    @BeforeClass
    public void setupAppium() throws Exception {
            DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:deviceName", "emulator-5554");
        capabilities.setCapability("appium:udid", "emulator-5554");
        capabilities.setCapability("appium:platformVersion", "11.0");
        capabilities.setCapability("appium:appPackage", "com.ilyin.alchemy");
        capabilities.setCapability("appium:appActivity", "com.ilyin.app_google_core.GoogleAppActivity");
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:noReset", false);
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:newCommandTimeout", 300);

        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), capabilities);
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(" Failed to create driver: " + e.getMessage());
            throw e;
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}