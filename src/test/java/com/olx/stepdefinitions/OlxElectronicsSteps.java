package com.olx.stepdefinitions;

import com.olx.pages.OlxElectronicsPage;
import com.olx.utils.WebDriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class OlxElectronicsSteps {

    private final WebDriver driver;
    private final OlxElectronicsPage electronicsPage;

    public OlxElectronicsSteps() {
        this.driver = WebDriverFactory.getDriver();
        this.electronicsPage = new OlxElectronicsPage(driver);
    }

    @Given("I am on the OLX home page")
    public void iAmOnTheOlxHomePage() {
        driver.get("https://www.olx.in/");
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.titleContains("OLX"));
    }

    @When("I navigate to Electronics & Appliances and select Washing Machines")
    public void iNavigateToElectronicsAndSelectWashingMachines() {
        electronicsPage.clickElectronicsAndAppliances();
        electronicsPage.clickWashingMachines();
    }

    @And("I apply the budget filter for {int} to {int}")
    public void iApplyTheBudgetFilterForTo(int min, int max) {
        electronicsPage.setBudgetSliderRange(min, max);
        electronicsPage.clickBudgetApplyButton();
    }

    @Then("the budget range filter should be applied successfully")
    public void theBudgetRangeFilterShouldBeAppliedSuccessfully() {
        Assert.assertTrue(
                electronicsPage.isBudgetFilterApplied(),
                "Budget range filter was NOT applied on Washing Machines listing"
        );
        System.out.println("✅ Range filter applied successfully: Budget " + 0 + " - " + 15000);
    }
}