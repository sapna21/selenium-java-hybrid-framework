package com.sdet.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	
	private static ExtentReports extent;  

    public static ExtentReports getReportInstance() {

        if (extent == null) {

            ExtentSparkReporter sparkReporter = 
                    new ExtentSparkReporter(
                            "test-output/ExtentReport.html"
                    );   //	Generates the HTML report

            sparkReporter.config().setDocumentTitle(
                    "SDET Automation Report"
            );

            sparkReporter.config().setReportName(
                    "UI Automation Test Results"
            );

            extent = new ExtentReports();   //	Manages the report

            extent.attachReporter(sparkReporter);   //Connects the report generator

            extent.setSystemInfo("Framework", "Selenium Java");  // Adds framework information
            extent.setSystemInfo("Test Runner", "TestNG");
            extent.setSystemInfo("Build Tool", "Maven");
        }

        return extent;
    }

}
