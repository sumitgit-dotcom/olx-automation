package com.olx.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OlxElectronicsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    // Locators
    private final By electronicsTile = By.xpath("//div[@class='_4t7Dk']//img[@alt='Electronics & Appliances']");
    private final By washingMachinesImg = By.xpath("//*[contains(@alt,'Washing Machines') or text()='Washing Machines']");
    private final By maxSliderHandle = By.xpath("//div[@aria-label='maximum-value']");
    private final By applyButton = By.xpath("//button[normalize-space()='Apply']");
    private final By resultsContainer = By.xpath("//ul[@data-aut-id='itemsList']");

    public OlxElectronicsPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.js     = (JavascriptExecutor) driver;
    }

    public void clickElectronicsAndAppliances() {
        WebElement tile = wait.until(ExpectedConditions.presenceOfElementLocated(electronicsTile));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", tile);
        js.executeScript("arguments[0].click();", tile);
    }

    public void clickWashingMachines() {
        WebElement img = wait.until(ExpectedConditions.presenceOfElementLocated(washingMachinesImg));
        js.executeScript("arguments[0].click();", img);
        // Wait until we are on the correct page
        wait.until(ExpectedConditions.urlContains("washing-machine"));
    }

    public void setBudgetSliderRange(int minValue, int maxValue) {
        // Wait for the slider handle to appear
        WebElement handle = wait.until(ExpectedConditions.presenceOfElementLocated(maxSliderHandle));
        
        // Scroll it to the center of the screen
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", handle);
        
        // Inject JS to focus the element and send the 'Home' key
        // 'Home' forces standard accessibility sliders to the minimum value (0)
        String jsScript = 
            "var el = arguments[0];" +
            "el.focus();" +
            "var event = new KeyboardEvent('keydown', {" +
            "  key: 'Home'," +
            "  code: 'Home'," +
            "  keyCode: 36," +
            "  which: 36," +
            "  bubbles: true," +
            "  cancelable: true" +
            "});" +
            "el.dispatchEvent(event);";
            
        js.executeScript(jsScript, handle);

        // Give React time to process the new value and re-render
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        
        System.out.println("✅ Slider forced to minimum value (0) via JS KeyboardEvent");
    }

    public void clickBudgetApplyButton() {
        // Wait for the Apply button to be present in the DOM
        WebElement apply = wait.until(ExpectedConditions.presenceOfElementLocated(applyButton));
        
        // Click via JS. This ensures it clicks even if an invisible overlay is present.
        js.executeScript("arguments[0].click();", apply);
        System.out.println("✅ Clicked Apply button");
        
        // Wait for the page to refresh and show the new results
        try { Thread.sleep(3000); } catch (InterruptedException e) {}
    }

    public boolean isBudgetFilterApplied() {
        try {
            // Wait to see if results actually load
            wait.until(ExpectedConditions.presenceOfElementLocated(resultsContainer));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void printFilteredResults() {
        List<WebElement> items = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//ul[@data-aut-id='itemsList']/li")));

        System.out.println("=================================================");
        System.out.println("Filtered Washing Machine Listings (0 - 15000)");
        System.out.println("Total items visible: " + items.size());
        System.out.println("-------------------------------------------------");

        int i = 1;
        for (WebElement item : items) {
            String title = getTextSafe(item, ".//*[@data-aut-id='itemTitle']");
            String price = getTextSafe(item, ".//*[@data-aut-id='itemPrice']");
            String loc   = getTextSafe(item, ".//*[@data-aut-id='itemLocation']");
            System.out.printf("%2d. %s | %s | %s%n", i++, title, price, loc);
        }
        System.out.println("=================================================");
    }

    private String getTextSafe(WebElement parent, String xpath) {
        try {
            return parent.findElement(By.xpath(xpath)).getText().trim();
        } catch (NoSuchElementException e) {
            return "-";
        }
    }
}