package com.debs.tests.githubAPIs;

import static org.hamcrest.Matchers.notNullValue;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.debs.builder.RequestBuilder;
import com.debs.client.RequestClient;
import com.debs.dataproviders.RepoDataProvider;
import com.debs.models.githubAPIs.CreateRepo;
import com.debs.routes.githubAPIs.Routes;
import com.debs.testutils.BaseTest;
import com.debs.testutils.TestContext;
import com.debs.utils.EnvReader;

import io.restassured.response.Response;

public class RepoTest extends BaseTest {
	
	private final static Logger logger=LogManager.getLogger(RepoTest.class);
	
	@Test(enabled =false)
	public void testMethod()
	{
	 new CreateRepo().resolveDynamicFields();
	}
	
	
	@Test(dataProvider = "createRepoData", dataProviderClass = RepoDataProvider.class,enabled =true)
    public void createRepo(CreateRepo data) {

        Response response = RequestClient.post(RequestBuilder.buildRequest(null, null, null, null, null, null, data, null,EnvReader.getToken()),Routes.CREATE_REPO ) ;
        String repoName = response.jsonPath().getString("name");
	    String owner = response.jsonPath().getString("owner.login");
             
        Assert.assertEquals(response.statusCode(), data.getExpectedStatus());
        String fullName = response.jsonPath().getString("full_name");
		assertTrue(fullName.contains(repoName));
		logger.info("Created repo {} ",repoName);
        
        deleteRepo(repoName, owner);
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
    @Test(dependsOnMethods = "createRepo",enabled =false)
    public void getRepo() {

    	 String repoName = (String) TestContext.get("repoName");
         String GITHUB_USERNAME=(String)TestContext.get("GITHUB_USERNAME");
         Map<String,Object> pathParams = Map.of("repoName",repoName,"GITHUB_USERNAME",GITHUB_USERNAME);

         Response response = RequestClient.get(
 				RequestBuilder.buildRequest(null, null, pathParams, null, null, null, null, null, null),
 				Routes.GET_REPO);

        Assert.assertEquals(response.statusCode(), 200);
        
        response.then().body("owner.id", notNullValue());
    }

    @Test(dependsOnMethods = "createRepo",enabled=false)
    public void testRepo() {

        String repoName = (String) TestContext.get("repoName");
        String GITHUB_USERNAME=(String)TestContext.get("GITHUB_USERNAME");
        System.out.println(repoName+"------"+GITHUB_USERNAME);
        
    }

    @Test(enabled=false)
    public void deleteRepo() {

        //String repoName = (String) TestContext.get("repoName");
        //String GITHUB_USERNAME=(String)TestContext.get("GITHUB_USERNAME");
        Map<String,Object> pathParams = Map.of("repoName","repo_33482" ,"GITHUB_USERNAME","testemail120325-hub");

        Response response = RequestClient.delete(
				RequestBuilder.buildRequest(null, null, pathParams, null, null, null, null, null, EnvReader.getToken()),
				Routes.DELETE_REPO);

        Assert.assertEquals(response.statusCode(), 204);
    }


	
	@Test(enabled =false)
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
