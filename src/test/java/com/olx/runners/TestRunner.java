package com.olx.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

@CucumberOptions(
        features = "src/test/resources/features", 
        glue = "com.olx.stepdefinitions", 
        tags = "@SearchTest", 
        plugin = {"pretty", "html:target/cucumber-reports/cucumber.html"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
    
    @Parameters({"browser"})
    @BeforeTest
    public void setBrowser(String browser) {
        System.setProperty("browser", browser);
    }
}