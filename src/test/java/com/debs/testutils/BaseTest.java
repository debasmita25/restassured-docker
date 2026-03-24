package com.debs.testutils;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.debs.utils.ConfigReader;
import com.debs.utils.RestAssuredConfig;

public class BaseTest {
	
	@BeforeSuite
	public void initialize()
	{
		ConfigReader.initialize();
	}

	@BeforeClass
	public void apiInitialize()
	{
		RestAssuredConfig.init();
	}
	
	@AfterMethod
	public void tearDown()
	{
		TestContext.clear();
	}
}
