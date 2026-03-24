package com.debs.utils;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;

public class RestAssuredConfig {

    public static void init() {
        RestAssured.baseURI = ConfigReader.getBaseURL();  //to declare base url globally

//        RestAssured.filters(
//            new RequestLoggingFilter(),   // to print request details for debugging
//            new ResponseLoggingFilter()  //to print response details for debugging
//        );

        RestAssured.requestSpecification = RestAssured   //Sets default headers for ALL requests
                .given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/vnd.github+json");

        RestAssured.useRelaxedHTTPSValidation();  //Ignores SSL certificate issues , useful for testing,dev env, not recommedende for prod testing
    }
}
