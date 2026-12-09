
package com.sdet.apiUtils;

import org.testng.Assert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class APIExtentReport {

    private static ExtentReports extent;
    private static ExtentTest test;

    public static void setupReport() {

        ExtentSparkReporter spark =
                new ExtentSparkReporter("test-output/APIExtentReport.html");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Project", "SDET API Automation");
        extent.setSystemInfo("Tool", "REST Assured");
        extent.setSystemInfo("Environment", APIConfig.getBaseURI());
    }

    public static void createTest(String testName) {
        test = extent.createTest(testName);
    }

    public static void logInfo(String message) {
        test.info(message);
    }

    public static void logPass(String message) {
        test.pass(message);
    }

    public static void logFail(String message) {
        test.fail(message);
    }
    
    public static void logAPIDetails(
            String method,
            String endpoint,
            int statusCode) {

        test.info("HTTP Method: " + method);
        test.info("Endpoint: " + endpoint);
        test.info("Response Status Code: " + statusCode);
    }

    public static void flushReport() {
        extent.flush();
    }
    
    public static void logResponseTime(long responseTime) {
        test.info("Response Time: " + responseTime + " ms");
    }
    
    
    public static void logRequestBody(String requestBody) {
        test.info("Request Body:");
        test.info(requestBody);
    } //Accepts the request body as a String.
		//Adds a Request Body section to the Extent Report.
		//Displays the JSON payload sent to the API.
    
    
    public static void logResponseBody(String responseBody) {
        test.info("Response Body:");
        test.info(responseBody);
    }
    
    public static void validateResponseTime(long responseTime) {
    	

        long threshold = APIConfig.getResponseTimeThreshold();

        Assert.assertTrue(
                responseTime < threshold,
                "API response time exceeded " + threshold
                + " ms. Actual: " + responseTime + " ms"
            );
    }
}
