package com.debs.dataproviders;

import org.testng.annotations.DataProvider;

import com.debs.models.githubAPIs.RepoTestData;
import com.debs.testutils.TestDataReader;

public class RepoDataProvider {

	@DataProvider(name = "createRepoData")
	public static Object[][] getCreateRepoData() {

		RepoTestData data = TestDataReader.getRepoTestData();

		return data.getCreateRepo().stream().map(create -> {
			if (create != null) {
				create.resolveDynamicFields(); // ✅ your logic
			}
			return new Object[] { create };
		}).toArray(Object[][]::new);

	}

	@DataProvider(name = "updateRepoData")
	public static Object[][] getUpdateRepoData() {

		RepoTestData data = TestDataReader.getRepoTestData();

		return data.getUpdateRepo().stream().map(update -> {
			if (update != null) {
				update.resolveDynamicFields();
			}
			return new Object[] { update };
		}).toArray(Object[][]::new);
	}
}