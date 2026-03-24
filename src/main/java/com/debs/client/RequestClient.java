package com.debs.client;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class RequestClient {

	public static Response get(RequestSpecification request, String endpoint) {
		return given().spec(request).when().get(endpoint);
	}

	public static Response post(RequestSpecification request, String endpoint) {
		return given().spec(request).when().post(endpoint);
	}

	public static Response put(RequestSpecification request, String endpoint) {
		return given().spec(request).when().put(endpoint);
	}

	public static Response delete(RequestSpecification request, String endpoint) {
		return given().spec(request).when().delete(endpoint);
	}
	
	public static Response patch(RequestSpecification request, String endpoint) {
		return given().spec(request).when().patch(endpoint);
	}
}
