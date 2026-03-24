package com.debs.models.githubAPIs;

import com.debs.testutils.DataGenerator;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CreateRepo {

	private String name;
	private String description;

	@JsonProperty("private")
	private boolean isPrivate;
	

	public void resolveDynamicFields() {

		if (name != null && name.contains("${random}")) {
			name = name.replace("${random}", DataGenerator.getFaker().number().digits(5));
//			System.out.println(name);
		}

		if (description != null && description.contains("${random}")) {
			description = description.replace("${random}", DataGenerator.getFaker().lorem().word());
		}
	}
}
