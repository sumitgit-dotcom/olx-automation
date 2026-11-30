package com.olx.stepdefinitions;

import com.olx.utils.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.testng.annotations.Parameters;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        // TestNG passes the parameter, but Cucumber hooks don't read it directly.
        // We rely on the system property set by Maven or TestNG.
    }

    @After
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}