package com.olx.stepdefinitions;
import com.olx.pages.OlxSearchPage;
import com.olx.utils.WebDriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class OlxSearchSteps {
	
	 private WebDriver driver;
	    private OlxSearchPage searchPage;
	    public OlxSearchSteps() {
	        this.driver = WebDriverFactory.getDriver();
	        this.searchPage = new OlxSearchPage(driver);
	    }
	   
	    
	    @When("I type {string} in the search box")
	    public void iTypeInTheSearchBox(String query) {
	        searchPage.enterSearchQuery(query);
	    }
	    
	    @And("I click on the search icon")
	    public void iClickOnTheSearchIcon() {
	        searchPage.clickSearchButton();
	    }
	    
	    @Then("I print the output displaying on the next page")
	    public void iPrintTheOutputDisplayingOnTheNextPage() {
	        searchPage.printSearchResults();
	    }

}
