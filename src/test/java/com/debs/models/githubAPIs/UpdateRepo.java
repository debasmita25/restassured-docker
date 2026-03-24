package com.debs.models.githubAPIs;

import com.debs.testutils.DataGenerator;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class UpdateRepo {
	private String description;

	@JsonProperty("private")
	private boolean isPrivate;
	

	public void resolveDynamicFields() {

		if (description != null && description.contains("${random}")) {
			description = description.replace("${random}", DataGenerator.getFaker().lorem().word());
		}
	}
}
