package com.debs.tests.githubAPIs;

import static org.testng.Assert.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.debs.builder.RequestBuilder;
import com.debs.client.RequestClient;
import com.debs.dataproviders.RepoDataProvider;
import com.debs.models.githubAPIs.CreateRepo;
import com.debs.models.githubAPIs.RepoTestData;
import com.debs.routes.githubAPIs.Routes;
import com.debs.testutils.BaseTest;
import com.debs.testutils.TestContext;
import com.debs.utils.EnvReader;

import io.restassured.response.Response;

public class RepoTest extends BaseTest {
	
	
	
	@Test
	public void testMethod()
	{
	 new CreateRepo().resolveDynamicFields();
	}
	
	
	@Test(dataProvider = "createRepoData", dataProviderClass = RepoDataProvider.class)
    public void createRepo(CreateRepo repoData) {

//        System.out.println(repoData);
        
        //repo_08371  repo_79075

        Response response = RequestClient.post(RequestBuilder.buildRequest(null, null, null, null, null, null, repoData, null,EnvReader.getToken()),Routes.CREATE_REPO ) ;
     

        Assert.assertEquals(response.statusCode(), 201);
        
        String repoName = response.jsonPath().getString("name");
	    String owner = response.jsonPath().getString("owner.login");

	    // 🔹 STORE (optional now)
	    TestContext.set("repoName", repoName);
	    TestContext.set("owner", owner);
        TestContext.set("createData", repoData);
        
        System.out.println(repoName);
    }


//    @Test(dependsOnMethods = "createRepo")
//    public void updateRepo() {
//
//        String repoName = (String) TestContext.get("repoName");
//        RepoData repoData = (RepoData) TestContext.get("createData");
//
//        Response response = given()
//                .header("Authorization", "Bearer " + TOKEN)
//                .contentType("application/json")
//                .body(repoData.getUpdate())
//                .patch("/repos/" + USERNAME + "/" + repoName);
//
//        Assert.assertEquals(response.statusCode(), 200);
//    }
//
//
//    @Test(dependsOnMethods = "updateRepo")
//    public void getRepo() {
//
//        String repoName = (String) TestContext.get("repoName");
//
//        Response response = given()
//                .header("Authorization", "Bearer " + TOKEN)
//                .get("/repos/" + USERNAME + "/" + repoName);
//
//        Assert.assertEquals(response.statusCode(), 200);
//    }
//
//
//    @Test(dependsOnMethods = "getRepo")
//    public void deleteRepo() {
//
//        String repoName = (String) TestContext.get("repoName");
//
//        Response response = given()
//                .header("Authorization", "Bearer " + TOKEN)
//                .delete("/repos/" + USERNAME + "/" + repoName);
//
//        Assert.assertEquals(response.statusCode(), 204);
//    }


	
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
