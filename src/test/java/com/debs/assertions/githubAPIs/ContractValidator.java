package com.debs.assertions.githubAPIs;

import static org.hamcrest.Matchers.notNullValue;

import io.restassured.response.Response;

public class ContractValidator {
	
	/*
	 * 
	 * A contract = rules of the API
It defines:

What fields should be present
Data types (string, number, etc.)
Required vs optional fields

	 */

    public static void validateSearchResponse(Response response) {

        response.then().assertThat()
                .statusCode(200)
                .body("items", notNullValue())
                .body("items[0].name", notNullValue())
                .body("items[0].owner.login", notNullValue());
    }
}
