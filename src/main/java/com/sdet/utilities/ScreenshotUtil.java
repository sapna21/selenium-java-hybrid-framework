package com.sdet.utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;



public class ScreenshotUtil {
	
	  public static String captureScreenshot(
	            WebDriver driver, String testName) {

	        if (driver == null) {
	            throw new IllegalArgumentException(
	                "WebDriver cannot be null"
	            );
	        }

	        String timestamp = LocalDateTime.now().format(
	            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
	        );

	        String fileName = testName + "_" + timestamp + ".png";

	        Path destination = Paths.get(
	            "test-output", "screenshots", fileName
	        );

	        try {
	            Files.createDirectories(destination.getParent());

	            File source = ((TakesScreenshot) driver)
	                    .getScreenshotAs(OutputType.FILE);

	            Files.copy(source.toPath(), destination);

	            return destination.toString();

	        } catch (IOException e) {
	            throw new RuntimeException(
	                "Unable to capture screenshot", e
	            );
	        }
	    }

}
