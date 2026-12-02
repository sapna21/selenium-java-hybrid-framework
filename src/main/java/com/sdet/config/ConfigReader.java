package com.sdet.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	  private static Properties properties;

	    static { //Runs once when the class is initialized
	        try {
	            FileInputStream file = new FileInputStream(    //Reads the properties file
	                "src/test/resources/config.properties"
	            );

	            properties = new Properties(); //	Stores configuration key-value pairs
	            properties.load(file);//Loads all configuration values

	            file.close();

	        } catch (IOException e) {
	            throw new RuntimeException(
	                "Unable to load config.properties", e
	            );
	        }
	    }

	    public static String getProperty(String key) {  //Retrieves a value using its key
	        return properties.getProperty(key);
	    }

}
