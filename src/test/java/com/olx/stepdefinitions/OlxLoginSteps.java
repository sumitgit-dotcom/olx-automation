package com.olx.stepdefinitions;

import com.olx.pages.OlxLoginPage;
import com.olx.utils.WebDriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class OlxLoginSteps {

    private WebDriver driver;
    private OlxLoginPage loginPage;

    public OlxLoginSteps() {
        this.driver = WebDriverFactory.getDriver(); 
        this.loginPage = new OlxLoginPage(driver);
    }

    @Given("I navigate to the OLX India home page")
    public void iNavigateToTheOlxIndiaHomePage() {
        driver.get("https://www.olx.in/");
        // Window maximize is handled in WebDriverFactory
    }

    @When("I click on the Post Ads button")
    public void iClickOnThePostAdsButton() {
        loginPage.clickPostAd();
    }

    @And("I click on Continue with Phone button")
    public void iClickOnContinueWithPhoneButton() {
        loginPage.clickContinueWithPhone();
    }

    @And("I enter the phone number {string}")
    public void iEnterThePhoneNumber(String phoneNumber) {
        loginPage.enterPhoneNumber(phoneNumber);
    }

    @Then("I click on the Next button")
    public void iClickOnTheNextButton() {
        loginPage.clickNextButton();
    }
}