package com.debs.models.githubAPIs;

import java.util.List;

import lombok.Data;

@Data
public class RepoTestData {

	private List<CreateRepo> createRepo;
	private List<UpdateRepo> updateRepo;

}
