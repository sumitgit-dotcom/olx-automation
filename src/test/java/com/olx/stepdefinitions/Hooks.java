package com.olx.stepdefinitions;
import com.olx.utils.WebDriverFactory;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {
	private WebDriver driver;

	 @Before
	    public void setUp() {
	        driver = WebDriverFactory.getDriver();
	        driver.get("https://www.olx.in/");
	        driver.manage().window().maximize();
	    }

}
