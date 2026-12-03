package com.olx.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
    	
    	
    	ChromeOptions options = new ChromeOptions();
    	
    	if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
    	    options.addArguments("--headless=new");
    	    options.addArguments("--disable-gpu");
    	    options.addArguments("--window-size=1920,1080");
    	    
    	    options.addArguments("--no-sandbox");
    	    options.addArguments("--disable-dev-shm-usage");
    	    options.addArguments("--remote-allow-origins=*");
    	}
    	options.addArguments(
    	    "--host-resolver-rules=MAP googleads.g.doubleclick.net 127.0.0.1," +
    	    "MAP pagead2.googlesyndication.com 127.0.0.1," +
    	    "MAP tpc.googlesyndication.com 127.0.0.1," +
    	    "MAP www.googletagservices.com 127.0.0.1," +
    	    "MAP securepubads.g.doubleclick.net 127.0.0.1"
    	);
    	
    	
    	
    	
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