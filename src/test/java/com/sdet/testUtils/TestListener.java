package com.sdet.testUtils;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.sdet.config.ConfigReader;
import com.sdet.driver.DriverManager;
import com.sdet.utilities.ScreenshotUtil;
import com.sdet.utilities.ExtentReportManager;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TestListener implements ITestListener{  //	TestNG listener interface
	
		  
		   private static ExtentReports extent =
		            ExtentReportManager.getReportInstance();

		    private static ThreadLocal<ExtentTest> extentTest =
		            new ThreadLocal<>();

		    @Override
		    public void onTestStart(ITestResult result) {   //Creates a report entry for each test

		        ExtentTest test =
		                extent.createTest(result.getName());

		        extentTest.set(test);

		        extentTest.get().info("Test execution started");
		        
		        test.info("Browser: " +
		                ConfigReader.getProperty("browser"));

		        test.info("Thread ID: " +
		                Thread.currentThread().getId());
		    }

		    @Override
		    public void onTestSuccess(ITestResult result) {   //	Marks the test as passed

		    	 long duration =
		    	            result.getEndMillis() - result.getStartMillis();
		    	 
		        extentTest.get().pass("Test passed successfully");
		        
		        extentTest.get().info(
		                "Execution time: " + duration + " ms"
		        );

		    }
		    @Override
		    public void onTestFailure(ITestResult result) {   //	Marks it failed and attaches screenshot
		    	
		    	long duration =
		    	        result.getEndMillis() - result.getStartMillis();

		        extentTest.get().fail(result.getThrowable());
		        
		        extentTest.get().info(
		                "Execution time: " + duration + " ms"
		        );

		        try {

		            String screenshotPath =
		                    ScreenshotUtil.captureScreenshot(   //Captures and saves the screenshot
		                            DriverManager.getDriver(),   //	Gets the current thread's browser
		                            result.getName()
		                    );

		            extentTest.get().addScreenCaptureFromPath(
		                    screenshotPath
		            );

		            System.out.println(
		                    "Failure screenshot saved: " + screenshotPath
		            );
		            
		            Allure.addAttachment(
		                    "Failure Screenshot",
		                    new ByteArrayInputStream(
		                            Files.readAllBytes(Paths.get(screenshotPath))  //screenshotPath stores its file location.
		                    )
		            );
		            System.out.println(
		                    "Failure screenshot saved: " + screenshotPath
		            );

		        } catch (Exception e) {

		            extentTest.get().warning(
		                    "Screenshot capture failed: " + e.getMessage()
		            );
		        }
		    }
		    
		    @Override
		    public void onFinish(   //	Saves the HTML report
		            org.testng.ITestContext context) {

		        extent.flush();

		        extentTest.remove();
		    }

	        

}
