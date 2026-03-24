package com.debs.routes.githubAPIs;

public class Routes {

//	private static final Logger logger = LogManager.getLogger(Routes.class);

	public static final String CREATE_REPO ="/user/repos";
	public static final String GET_REPO =
            "/repos/{GITHUB_USERNAME}/{repoName}";
	
	public static final String UPDATE_REPO = "/repos/{GITHUB_USERNAME}/{repoName}";

	public final static String ADD_REPO_TOPICS = "/repos/{GITHUB_USERNAME}/{repoName}/topics";

	public final static String GET_REPO_TOPICS = "/repos/{GITHUB_USERNAME}/{repoName}/topics";
	

	public static final String SEARCH_REPO = "/search/repositories";
	

	public static final String LIST_USER_REPOS = "/users/{GITHUB_USERNAME}/repos";
	

	public static final String DELETE_REPO= "/repos/{GITHUB_USERNAME}/{repoName}";
	

}
