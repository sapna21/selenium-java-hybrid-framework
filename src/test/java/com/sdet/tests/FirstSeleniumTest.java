package com.sdet.tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.base.BaseTest;

public class FirstSeleniumTest extends BaseTest {
	
	  @Test
	
	public void verifyGoogleTitle() {

        
            driver.get("https://www.google.com");

            String actualTitle = driver.getTitle();

            System.out.println("Page title: " + actualTitle);

            Assert.assertTrue(
                actualTitle.toLowerCase().contains("google"),
                "Google page title validation failed"
            );

        } 
}



