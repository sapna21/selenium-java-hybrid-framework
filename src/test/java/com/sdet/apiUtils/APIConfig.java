package com.sdet.apiUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class APIConfig {
	
	
	private static Properties properties = new Properties();
	
	static {
		try {
			 FileInputStream file = new FileInputStream(
	                    "src/test/resources/api.properties");

	            properties.load(file);
	            file.close();
		} catch(IOException e) {
			throw new RuntimeException("Failed to load API properties", e);
			
		}
	}
	

	

    public static String getBaseURI() {
    	
    	
    	 String environment = System.getProperty("environment");
    	 

    	    if (environment == null) {
    	        environment = properties.getProperty("environment");
    	    }
			/*
			 * System.out.println("Environment: " + environment);
			 * System.out.println("Base URI: " + properties.getProperty(environment +
			 * ".baseURI"));
			 */
    	
        return properties.getProperty(environment + ".baseURI");
    }
    
    public static long getResponseTimeThreshold() {
        return Long.parseLong(
            properties.getProperty("response.time.threshold", "2000")
        );
    }
    
   // Reads response.time.threshold from api.properties.
	//Converts the value from String into a long.
	//Uses 2000 ms as a fallback if the property is missing.
	
    
}
