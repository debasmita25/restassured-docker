package com.debs.testutils;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.debs.builder.RequestBuilder;
import com.debs.client.RequestClient;
import com.debs.models.githubAPIs.UpdateRepo;
import com.debs.routes.githubAPIs.Routes;
import com.debs.utils.ConfigReader;
import com.debs.utils.EnvReader;
import com.debs.utils.RestAssuredConfig;

import io.restassured.response.Response;

public class BaseTest {
	
	private final static Logger logger=LogManager.getLogger(BaseTest.class);

	@BeforeSuite
	public void initialize() {
		ConfigReader.initialize();
		logger.info("config initialize method executed successfully");
	}

	@BeforeClass
	public void apiInitialize() {
		RestAssuredConfig.init();
		logger.info("Restassured config initialize method executed successfully");
	}

	@AfterMethod
	public void tearDown() {
		TestContext.clear();
	}
	
	public void updateRepo(String repoName,UpdateRepo body, String GITHUB_USERNAME) {

		
		Map<String, Object> pathParams = Map.of("repoName", repoName, "GITHUB_USERNAME", GITHUB_USERNAME);

		Response response = RequestClient.patch(
				RequestBuilder.buildRequest(null, null, pathParams, null, null, null, body, null, EnvReader.getToken()),
				Routes.UPDATE_REPO);
		assertEquals(response.getStatusCode(), 200);
		String description = response.jsonPath().getString("description");
		assertTrue(description.contains(body.getDescription()));
		logger.info("updated repo {} ",repoName);
	}
	

	public void getRepo(String repoName, String GITHUB_USERNAME) {

		// String repoName = (String) TestContext.get("repoName");
		// String GITHUB_USERNAME=(String)TestContext.get("GITHUB_USERNAME");
		Map<String, Object> pathParams = Map.of("repoName", repoName, "GITHUB_USERNAME", GITHUB_USERNAME);

		Response response = RequestClient.get(
				RequestBuilder.buildRequest(null, null, pathParams, null, null, null, null, null, null),
				Routes.GET_REPO);
		
		assertEquals(response.getStatusCode(), 200);
		String fullName = response.jsonPath().getString("full_name");
		assertTrue(fullName.contains(repoName));
		logger.info("Retrieved repo {} ",repoName);
	}
	
	public void deleteRepo(String repoName, String GITHUB_USERNAME) {

		// String repoName = (String) TestContext.get("repoName");
		// String GITHUB_USERNAME=(String)TestContext.get("GITHUB_USERNAME");
		Map<String, Object> pathParams = Map.of("repoName", repoName, "GITHUB_USERNAME", GITHUB_USERNAME);

		Response response = RequestClient.delete(
				RequestBuilder.buildRequest(null, null, pathParams, null, null, null, null, null, EnvReader.getToken()),
				Routes.DELETE_REPO);
		assertEquals(response.getStatusCode(), 204);
		logger.info("deleted repo {} ",repoName);
	}
}
