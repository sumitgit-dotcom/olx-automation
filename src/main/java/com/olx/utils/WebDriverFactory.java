package com.olx.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            // Reads browser from the TestNG XML parameter
            String browser = System.getProperty("browser", "chrome").toLowerCase();
            
            switch (browser) {
                case "firefox": driver.set(new FirefoxDriver()); break;
                case "edge": driver.set(new EdgeDriver()); break;
                default: driver.set(new ChromeDriver()); break;
            }
            driver.get().manage().window().maximize();
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}