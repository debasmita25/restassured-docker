package com.debs.dataproviders;

import java.util.List;

import org.testng.annotations.DataProvider;

import com.debs.models.githubAPIs.CreateRepo;
import com.debs.models.githubAPIs.RepoTestData;
import com.debs.testutils.TestDataReader;

public class RepoDataProvider {

	@DataProvider(name = "createRepoData", parallel = true)
	public Object[][] getCreateRepoData() {

		List<RepoTestData> dataList = TestDataReader.getRepoTestData("test-data/repoTest.json");

		return dataList.stream().map(data -> {
			CreateRepo create = data.getCreateRepo();

			if (create != null) {
				create.resolveDynamicFields();
			}

			return new Object[] { create };
		}).toArray(Object[][]::new);
	}

	@DataProvider(name = "repoTestData", parallel = true)
	public Object[][] getRepoData() {

		List<RepoTestData> dataList = TestDataReader.getRepoTestData("test-data/repoTest.json");

		// Resolve dynamic values BEFORE passing to test
		dataList.forEach(data -> {
			if (data.getCreateRepo() != null) {
				data.getCreateRepo().resolveDynamicFields();
			}
			if (data.getUpdateRepo() != null) {
				data.getUpdateRepo().resolveDynamicFields();
			}
		});

		return dataList.stream().map(data -> new Object[] { data }).toArray(Object[][]::new);
	}
}
