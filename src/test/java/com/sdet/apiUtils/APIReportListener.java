
package com.sdet.apiUtils;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class APIReportListener implements ITestListener {

    @Override
    public void onStart(org.testng.ITestContext context) {
        APIExtentReport.setupReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        APIExtentReport.createTest(result.getMethod().getMethodName());
        APIExtentReport.logInfo("API test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        APIExtentReport.logPass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        APIExtentReport.logFail(
                "Test failed: " + result.getThrowable().getMessage());
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        APIExtentReport.flushReport();
    }
}
