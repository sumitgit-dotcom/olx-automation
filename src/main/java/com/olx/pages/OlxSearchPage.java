package com.olx.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OlxSearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchBox = By.xpath("//input[@aria-label='search-box']");
    
    // More specific locator: Wait for the UL container first, then get LI items
    private By itemsListContainer = By.xpath("//ul[@data-aut-id='itemsList']");
    private By resultItems = By.xpath("//ul[@data-aut-id='itemsList']//li[@data-aut-id='itemBox']");

    public OlxSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increased timeout
    }

    public void enterSearchQuery(String query) {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        search.clear();
        search.sendKeys(query);
    }

    public void clickSearchButton() {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        search.sendKeys(Keys.ENTER);
    }

    public void printSearchResults() {
        try {
        	System.out.println(driver.getPageSource());
            // Step 1: Wait for the UL container to be present
            wait.until(ExpectedConditions.presenceOfElementLocated(itemsListContainer));
            
            // Step 2: Now find all LI items within that container
            List<WebElement> results = driver.findElements(resultItems);

            if (results.isEmpty()) {
                System.out.println("Search completed, but no results were found.");
                System.out.println("Current URL: " + driver.getCurrentUrl());
            } else {
                System.out.println("========== SEARCH RESULTS ==========");
                int limit = Math.min(results.size(), 5); 
                for (int i = 0; i < limit; i++) {
                    String resultText = results.get(i).getText().replace("\n", " | ");
                    System.out.println((i + 1) + ". " + resultText);
                }
                System.out.println("Total results found: " + results.size());
                System.out.println("====================================");
            }
        } catch (Exception e) {
            System.out.println("Could not find the results container. The page may not have loaded correctly.");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page Title: " + driver.getTitle());
            e.printStackTrace();
        }
    }
}