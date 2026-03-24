package com.debs.models.githubAPIs;

import com.debs.testutils.DataGenerator;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CreateRepo {

	private String testName;
	private String name;
	private String description;

	@JsonProperty("private")
	private boolean isPrivate;
	private int expectedStatus;
	

	public void resolveDynamicFields() {

		if (name != null && name.contains("${random}")) {
			name = name.replace("${random}", 
			        System.currentTimeMillis() + "_" +
			                DataGenerator.getFaker().number().digits(3));
//			System.out.println(name);
		}

		if (description != null && description.contains("${random}")) {
			description = description.replace("${random}", DataGenerator.getFaker().lorem().word());
		}
	}
}
