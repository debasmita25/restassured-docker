package com.debs.testutils;

import java.io.InputStream;

import com.debs.models.githubAPIs.RepoTestData;
import com.debs.utils.ResourceLoader;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TestDataReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static RepoTestData getRepoTestData() {
        try {
            InputStream is = ResourceLoader.loadFile("test-data/repoTestData.json");

            return MAPPER.readValue(is, RepoTestData.class);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load test data", e);
        }
    }
}