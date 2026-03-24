package com.debs.utils;

import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ConfigReader {
	
	private static Logger logger=LogManager.getLogger(ConfigReader.class);
	private static Properties prop;
	
	private static Properties loadProperties()
	{
		prop = new Properties();
		try {
			prop.load(ResourceLoader.loadFile("config.properties"));
			logger.info("{} file is loaded","config.properties");
		} catch (IOException e) {
			logger.info("{} file not loaded","config.properties");
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		
		return prop;
	}
	
	public static void initialize()
	{
		//load the properties file to read configuration file
		loadProperties();
		
		//Get all property keys and replace the value with environmental value
		for(String key:prop.stringPropertyNames())
		{
			if(System.getProperties().containsKey(key))
			{
				prop.setProperty(key, System.getProperty(key));
			}
			
			//print into the console
			logger.info("{} = {}",key,prop.getProperty(key));
		}
	}
	
	public static String getProperty(String key)
	{
		String value = System.getProperty(key);
		if(value == null)
		{
			return prop.getProperty(key);
		}
		return value;
	}
	
	public static String getBaseURL()
	{
	  String env = System.getProperty("test.environment")!=null? System.getProperty("test.environment"): prop.getProperty("test.environment");
	  return prop.getProperty(env+".baseUrl");
	}

}
