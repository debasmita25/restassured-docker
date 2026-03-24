package com.debs.assertions.githubAPIs;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

import java.io.IOException;

import com.debs.utils.ResourceLoader;

import io.restassured.response.Response;

public class SchemaValidator {
	
	public static void validateSchema(Response response,String schemaFile)
	
	{
		String fileName = "schemas"+schemaFile;
		try {
			response.then().assertThat().body(matchesJsonSchema(ResourceLoader.loadFile(fileName)));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
