package com.sdet.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.pages.LoginPage;
import com.sdet.base.BaseTest;
import com.sdet.config.ConfigReader;

public class LogoutTest extends BaseTest{
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyLogout() {

        // Open login page
		getDriver().get(ConfigReader.getProperty("url"));

		

        // Create LoginPage object
		LoginPage loginPage = new LoginPage(getDriver());

        // Login first
        loginPage.login("tomsmith", "SuperSecretPassword!");

        // Verify successful login
        Assert.assertTrue(
            loginPage.getFlashMessage()
                .contains("You logged into a secure area!")
        );

        // Logout
        loginPage.clickLogout();
        System.out.println(
        	    "URL after logout: " + getDriver().getCurrentUrl()
        	);

        // Verify user returned to login page
        Assert.assertTrue(
            loginPage.isLoginPageDisplayed(),
            "User was not redirected to login page"
        );
        
        System.out.println(
        	    "LogoutTest running on thread: "
        	    + Thread.currentThread().getId()
        	);
    }

}
