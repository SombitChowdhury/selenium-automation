package com.selenium.project.tests;

import com.selenium.project.base.BaseTest;
import com.selenium.project.pages.HomePage;
import com.selenium.project.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    
    @Test
    public void testSuccessfulLogin() {
        // Navigate to REAL test website - SauceDemo
        navigateToUrl("https://www.saucedemo.com/");
        
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        
        // Perform login with REAL test credentials
        loginPage.login("standard_user", "secret_sauce");
        
        // Verify login success
        Assert.assertTrue(homePage.isHomePageDisplayed(), "User should be logged in successfully");
        
        // Logout to clean up
        homePage.logout();
    }
    
    @Test
    public void testInvalidLogin() {
        navigateToUrl("https://www.saucedemo.com/");
        
        LoginPage loginPage = new LoginPage(driver);
        
        // Perform login with invalid credentials
        loginPage.login("invalid_user", "wrong_password");
        
        // Verify error message
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Username and password do not match"), 
                         "Error message should indicate login failure");
    }
    
    @Test
    public void testLockedOutUser() {
        navigateToUrl("https://www.saucedemo.com/");
        
        LoginPage loginPage = new LoginPage(driver);
        
        // Try to login with locked out user
        loginPage.login("locked_out_user", "secret_sauce");
        
        // Verify error message for locked user
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Sorry, this user has been locked out"), 
                         "Error message should indicate user is locked out");
    }
    
    // Data Provider for data-driven testing
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"standard_user", "secret_sauce", true},
            {"locked_out_user", "secret_sauce", false},
            {"problem_user", "secret_sauce", true},
            {"", "secret_sauce", false},
            {"standard_user", "", false},
            {"invalid_user", "wrong_password", false}
        };
    }
    
    @Test(dataProvider = "loginData")
    public void testLoginWithData(String username, String password, boolean expectedSuccess) {
        navigateToUrl("https://www.saucedemo.com/");
        
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        
        // Perform login
        loginPage.login(username, password);
        
        if (expectedSuccess) {
            // Verify login success
            Assert.assertTrue(homePage.isHomePageDisplayed(), 
                "Login should be successful for username: " + username);
            
            // Logout for next test
            homePage.logout();
        } else {
            // Verify login failure - should stay on login page or show error
            Assert.assertTrue(loginPage.isLoginPageDisplayed() || 
                             loginPage.getErrorMessage().contains("Epic sadface"), 
                "Login should fail for username: " + username);
        }
    }
}