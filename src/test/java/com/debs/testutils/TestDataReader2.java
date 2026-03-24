package com.debs.testutils;

import java.io.File;
import java.io.InputStream;
import java.util.List;

import org.testng.internal.protocols.Input;

import com.debs.models.githubAPIs.RepoTestData;
import com.debs.utils.ResourceLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TestDataReader2 {

	private static final ObjectMapper mapper = new ObjectMapper();

	public static List<RepoTestData> getRepoTestData(String filePath) {
		try {
			InputStream is = ResourceLoader.loadFile(filePath);
			return mapper.readValue(is, new TypeReference<List<RepoTestData>>() {
			});
		} catch (Exception e) {
			throw new RuntimeException("Failed to read test data", e);
		}
	}
}

//
//try {
//    ObjectMapper mapper = new ObjectMapper();
//    InputStream is = ResourceLoader.loadFile(path);
//    return mapper.readValue(
//            is,
//            mapper.getTypeFactory().constructCollectionType(List.class, clazz)
//        );
//} catch (Exception e) {
//    throw new RuntimeException("Failed to read test data", e);
//}
//}
//}