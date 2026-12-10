package com.sdet.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.base.BaseTest;
import com.sdet.config.ConfigReader;
import com.sdet.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(
        dataProvider = "loginData",
        dataProviderClass = TestDataProvider.class,
        retryAnalyzer = RetryAnalyzer.class
    )
    public void verifyLoginWithMultipleData(
            String username, String password, String scenario) {

        getDriver().get(ConfigReader.getProperty("url"));

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(username, password);

        String message = loginPage.getFlashMessage();
        //System.out.println("Scenario: " + scenario);
       // System.out.println("Username: " + username);
        //System.out.println("Actual message: " + message);
        //System.out.println("Current URL: " + getDriver().getCurrentUrl());

        if (scenario.equalsIgnoreCase("validLogin")) {

            Assert.assertTrue(
                message.contains("You logged into a secure area!"),
                "Valid login failed"
            );

        } else if (scenario.equalsIgnoreCase("invalidLogin")) {

            Assert.assertTrue(
                message.contains("Your username is invalid!"),
                "Invalid login validation failed"
            );

        }

        System.out.println(
            "Executed scenario: " + scenario
        );
    }
}


//    
//    @Test
//    public void verifyScreenshotOnFailure() {
//
//        getDriver().get(
//            ConfigReader.getProperty("url")
//        );
//
//        Assert.fail("Intentional failure to test screenshot capture");
//    }
//	


