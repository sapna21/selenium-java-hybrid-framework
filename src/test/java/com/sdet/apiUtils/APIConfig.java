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
	
    
}
