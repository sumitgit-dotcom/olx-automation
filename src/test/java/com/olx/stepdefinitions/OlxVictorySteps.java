package com.olx.stepdefinitions;

import com.olx.pages.OlxVictoryPage;
import com.olx.utils.WebDriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public class OlxVictorySteps {

    private final WebDriver driver;
    private final OlxVictoryPage victoryPage;

    public OlxVictorySteps() {
        this.driver = WebDriverFactory.getDriver();
        this.victoryPage = new OlxVictoryPage(driver);
    }

    @Given("I am on the mobile OLX home page")
    public void iAmOnTheMobileOlxHomePage() {
        // Set mobile viewport size
        driver.manage().window().setSize(new Dimension(390, 844));
        driver.get("https://www.olx.in/");
        
        // Wait for initial page load
        try { Thread.sleep(3000); } catch (InterruptedException e) {}
        System.out.println("✅ Navigated to Mobile OLX.");
    }

    @When("I navigate to the Voices of Victory section")
    public void iNavigateToTheVoicesOfVictorySection() {
        victoryPage.scrollToVoicesOfVictory();
    }

    @And("I print the content of the Voices of Victory cards")
    public void iPrintTheContentOfTheVoicesOfVictoryCards() {
        victoryPage.printVictoryContent();
    }
}