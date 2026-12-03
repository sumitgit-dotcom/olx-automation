package com.olx.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

@CucumberOptions(
    features = "src/test/resources/features",
    glue     = "com.olx.stepdefinitions",
    tags     = "@only-victory-test",   // <--- CHANGED THIS LINE
    plugin   = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json"
    }
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @BeforeTest
    @Parameters("browser")
    public void setBrowser(@Optional("chrome") String browser) {
        System.setProperty("browser", browser);
        System.out.println("[TestRunner] browser = " + browser);
        System.out.println("[TestRunner] tags    = @only-victory-test");
    }
}