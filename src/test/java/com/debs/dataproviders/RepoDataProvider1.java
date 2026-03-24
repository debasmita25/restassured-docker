//package com.debs.dataproviders;
//
//import java.util.List;
//
//import org.testng.annotations.DataProvider;
//
//import com.debs.models.githubAPIs.CreateRepo;
//import com.debs.models.githubAPIs.RepoTestData;
//import com.debs.models.githubAPIs.UpdateRepo;
//import com.debs.testutils.TestDataReader;
//
//public class RepoDataProvider1 {
//
//	@DataProvider(name = "createRepoData", parallel = true)
//	public Object[][] getCreateRepoData() {
////
//////		List<RepoTestData> dataList = TestDataReader.getRepoTestData("test-data/repoTest.json");
////
//////		return dataList.stream().map(data -> {
//////			CreateRepo create = data.getCreateRepo();
////
////			if (create != null) {
////				create.resolveDynamicFields();
////			}
////
////			return new Object[] { create };
////		}).toArray(Object[][]::new);
////	}
//	
//	@DataProvider(name = "updateRepoData", parallel = true)
//	public Object[][] getUpdateRepoData() {
//
//		List<RepoTestData> dataList = TestDataReader.getRepoTestData("test-data/repoTest.json");
//
//		return dataList.stream().map(data -> {
//			UpdateRepo update = data.getUpdateRepo();
//
//			if (update != null) {
//				update.resolveDynamicFields();
//			}
//
//			return new Object[] { update };
//		}).toArray(Object[][]::new);
//	}
//	
//	
//
//	@DataProvider(name = "repoTestData", parallel = true)
//	public Object[][] getRepoData() {
//
//		List<RepoTestData> dataList = TestDataReader.getRepoTestData("test-data/repoTest.json");
//
//		// Resolve dynamic values BEFORE passing to test
//		dataList.forEach(data -> {
//			if (data.getCreateRepo() != null) {
//				data.getCreateRepo().resolveDynamicFields();
//			}
//			if (data.getUpdateRepo() != null) {
//				data.getUpdateRepo().resolveDynamicFields();
//			}
//		});
//
//		return dataList.stream().map(data -> new Object[] { data }).toArray(Object[][]::new);
//	}
//}
