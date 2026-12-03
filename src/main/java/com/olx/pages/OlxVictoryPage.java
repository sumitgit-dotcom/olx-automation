package com.olx.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OlxVictoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    // Locator that looks for the exact text anywhere in a header or div
    private final By victoryHeader = By.xpath("//*[normalize-space(text())='Voices of Victory' or normalize-space()='Voices of Victory']");

    public OlxVictoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js     = (JavascriptExecutor) driver;
    }

    public void scrollToVoicesOfVictory() {
        // Scroll all the way to the footer
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        
        // Wait 5 seconds for any lazy-loaded sections to render
        try { Thread.sleep(5000); } catch (InterruptedException e) {}

        // Check if it exists now
        if (driver.findElements(victoryHeader).isEmpty()) {
             throw new RuntimeException("❌ The 'Voices of Victory' section is NOT present on the live OLX homepage. It may have been removed or A/B tested out.");
        }
        
        System.out.println("✅ Found 'Voices of Victory' section.");
    }

    public void printVictoryContent() {
        WebElement header = wait.until(ExpectedConditions.presenceOfElementLocated(victoryHeader));
        
        // Move up to the main container that holds the cards (usually the parent div)
        WebElement sectionContainer = header.findElement(By.xpath("./ancestor::div[1]"));
        
        // Print the entire text content of the section
        String fullText = sectionContainer.getText().trim();
        
        System.out.println("\n=================================================");
        System.out.println("Voices of Victory Content:");
        System.out.println("-------------------------------------------------");
        System.out.println(fullText);
        System.out.println("=================================================\n");
    }
}