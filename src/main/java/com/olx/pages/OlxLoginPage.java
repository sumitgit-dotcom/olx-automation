package com.olx.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OlxLoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Updated Post Ad locator based on your input
    private By postAdButton = By.xpath("//div[@class='_3pmp_']");
    
    // Existing locators
    private By continueWithPhoneBtn = By.xpath("//button[@class='_2_foQ rui-apowA rui-htytx rui-UGVY0 rui-oAVsQ']");
    private By phoneInput = By.xpath("//input[@id='phone']");
    private By nextBtn = By.xpath("//button[@class='_2sWUW rui-apowA rui-E75l5 rui-UGVY0']");

    public OlxLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickPostAd() {
        wait.until(ExpectedConditions.elementToBeClickable(postAdButton)).click();
    }

    public void clickContinueWithPhone() {
        wait.until(ExpectedConditions.elementToBeClickable(continueWithPhoneBtn)).click();
    }

    public void enterPhoneNumber(String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phoneNumber);
    }

    public void clickNextButton() {
        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
    }
}