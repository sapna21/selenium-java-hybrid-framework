package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
	

    // Locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By flashMessage = By.id("flash");
    private By logoutButton = By.cssSelector(
    	    "a[href='/logout']"
    	);


    // Constructor(call parent class constructor)
    public LoginPage(WebDriver driver) {
     super(driver);
    }

    // Login actions
    public void enterUsername(String username) {
    	enterText(usernameField, username);
    }

    public void enterPassword(String password) {
    	enterText(passwordField, password);
    }

    public void clickLogin() {
       click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
   
    // Logout action
    public void clickLogout() {
        click(logoutButton);
    }

 // Validation methods
    public String getFlashMessage() {
        return getText(flashMessage);
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .urlContains("/login")
        );
    }
}
