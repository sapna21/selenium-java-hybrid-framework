
package com.sdet.testUtils;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class UIReportListener implements ITestListener {

    @Override
    public void onStart(org.testng.ITestContext context) {
        UIExtentReport.setupReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        UIExtentReport.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        UIExtentReport.getTest().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        UIExtentReport.getTest().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        UIExtentReport.getTest().skip("Test skipped");
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        UIExtentReport.flushReport();
    }
}
