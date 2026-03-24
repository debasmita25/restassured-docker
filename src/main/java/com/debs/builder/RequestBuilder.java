package com.debs.builder;

import java.io.File;
import java.util.Map;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestBuilder {

	public static RequestSpecification buildRequest(Map<String, String> headers, Map<String, Object> queryParams,
			Map<String, Object> pathParams, Map<String, Object> formParams, Map<String, Object> cookies,
			Map<String, File> multiPartParams, Object body, ContentType contentType, String authToken) {

		RequestSpecBuilder builder = new RequestSpecBuilder();

		// Headers
		if (headers != null && !headers.isEmpty()) {
			builder.addHeaders(headers);
		}

		// Query Params
		if (queryParams != null && !queryParams.isEmpty()) {
			builder.addQueryParams(queryParams);
		}

		// Path Params
		if (pathParams != null && !pathParams.isEmpty()) {
			builder.addPathParams(pathParams);
		}

		// Form Params
		if (formParams != null && !formParams.isEmpty()) {
			builder.addFormParams(formParams);
		}

		// Cookies
		if (cookies != null && !cookies.isEmpty()) {
			builder.addCookies(cookies);
		}

		// Multipart (file upload / form-data)
		if (multiPartParams != null && !multiPartParams.isEmpty()) {
			multiPartParams.forEach((key, value) -> builder.addMultiPart(key, value));
		}

		// Body
		if (body != null) {
			builder.setBody(body);
		}

//		System.out.println(body);
		// Content Type
		if (contentType != null) {
			builder.setContentType(contentType);
		}

//		System.out.println("authToken"+authToken);
		// Auth (Bearer example)
		if (authToken != null) {
			builder.addHeader("Authorization", "Bearer " + authToken);
		}

		return builder.build();
	}

}

/*
 * 
 * Map<String, Object> headers = Map.of( "Custom-Header", "value" );
 * 
 * Map<String, Object> queryParams = Map.of( "page", 1, "size", 10 );
 * 
 * Map<String, Object> pathParams = Map.of( "userId", 123 );
 * 
 * Map<String, Object> formParams = Map.of( "username", "test", "password",
 * "123" );
 * 
 * Map<String, File> multiPartParams = new HashMap<>();
multiPartParams.put("file", new File("C:/files/sample.pdf"));
multiPartParams.put("image", new File("C:/files/photo.png"));
 * 
 * Map<String, Object> cookies = Map.of( "session_id", "abc123" );
 * 
 * RequestSpecification request = RequestBuilder.buildRequest( headers,
 * queryParams, pathParams, formParams, cookies, multiPartParams,
 * "{\"name\":\"Debasmita\"}", ContentType.JSON, TokenManager.getToken() );
 * 
 * given() .spec(request) .when() .post("/users/{userId}") .then()
 * .statusCode(200);
 */