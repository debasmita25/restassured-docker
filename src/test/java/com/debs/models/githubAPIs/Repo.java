 package com.debs.models.githubAPIs;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.javafaker.Faker;

public class Repo {

	private String name;
	private String description;
	@JsonProperty("private")
	private boolean isPrivate;
	Faker faker = new Faker();

	public void resolveDynamicFields() {

		if (name != null && name.contains("${random}")) {
			name = name.replace("${random}", faker.number().digits(5));
		}

		if (description != null && description.contains("${random}")) {
			description = description.replace("${random}", faker.lorem().word());
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDecsription(String decsription) {
		this.description = decsription;
	}

	public boolean isPrivate() {
		return isPrivate;
	}

	public void setPrivate(boolean isPrivate) {
		this.isPrivate = isPrivate;
	}

}
