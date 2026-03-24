package com.debs.testutils;

import java.io.InputStream;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.debs.utils.ResourceLoader;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TestDataReader1 {
	
	/*
	 * 
	 * faker.name().fullName();
faker.internet().emailAddress();
faker.phoneNumber().cellPhone();
faker.company().name();
faker.address().city();
faker.number().digits(5);
	 */
	
	private static Logger logger=LogManager.getLogger(TestDataReader1.class);
	
	
		 public static <T> List<T> readList(String path, Class<T> clazz) {

		        try {
		            ObjectMapper mapper = new ObjectMapper();
		            InputStream is = ResourceLoader.loadFile(path);

		            String json = new String(is.readAllBytes());

		            // 🔥 Delegate to resolver
		            json = PlaceholderResolver.resolve(json);

		            return mapper.readValue(
		                json,
		                mapper.getTypeFactory().constructCollectionType(List.class, clazz)
		            );

		        } catch (Exception e) {
		            throw new RuntimeException(e);
		        }
		    }
    }
	
	


