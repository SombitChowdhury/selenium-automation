package com.selenium.project.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Correct locators for saucedemo.com
    @FindBy(className = "app_logo")
    private WebElement appLogo;
    
    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;
    
    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;
    
    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;
    
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    public boolean isHomePageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(appLogo));
            return appLogo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void logout() {
        menuButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
}