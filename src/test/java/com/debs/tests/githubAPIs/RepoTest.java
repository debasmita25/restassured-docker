package com.debs.tests.githubAPIs;

import static org.testng.Assert.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.debs.builder.RequestBuilder;
import com.debs.client.RequestClient;
import com.debs.routes.githubAPIs.Routes;
import com.debs.testutils.BaseTest;

import io.restassured.response.Response;

public class RepoTest extends BaseTest {

	
	@Test
	public void getRepoTest() {
//		String repoName = (String) TestContext.get("repoName");
		Map<String, Object> pathParams = new HashMap<>();
//		System.out.println("TestContext repoName------> " + (String) TestContext.get("repoName"));
//		System.out.println("TestContext username-----> "+(String) TestContext.get("GITHUB_USERNAME"));
		// pathParams.put("repoName", (String) TestContext.get("repoName"));
		pathParams.put("repoName", "repo_57529");
		pathParams.put("GITHUB_USERNAME", "testemail120325-hub");

		// repo_51737 repo_57529
		Response response = RequestClient.get(
				RequestBuilder.buildRequest(null, null, pathParams, null, null, null, null, null, null),
				Routes.GET_REPO);
		// Response response = RestClient.delete("/repos/{owner}/{repo}", repoName);

		assertEquals(response.getStatusCode(), 200);
	}
}
