package com.olx.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

@CucumberOptions(
        features = "src/test/resources/features", 
        glue = "com.olx.stepdefinitions", 
        tags = "@PostAd", // <--- THIS RUNS ONLY THE POST AD TEST
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html"
        },
        monochrome = true
)

public class TestRunner extends AbstractTestNGCucumberTests {
	
	
	 
    }


