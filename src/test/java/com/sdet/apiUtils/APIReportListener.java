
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
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (APIExtentReport.getTest() != null) {
            APIExtentReport.getTest().pass("API test passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	 if (APIExtentReport.getTest() != null) {
    		 APIExtentReport.getTest().fail(result.getThrowable());
    	 }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
    	 if (APIExtentReport.getTest() != null) {
    		 APIExtentReport.getTest().skip("API test skipped");
    	 }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        APIExtentReport.flushReport();
    }
}
