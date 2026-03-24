package com.debs.testutils;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

	/*
	 * 
	 * This ensures:
	 * 
	 * Each test thread gets its own separate data No data collision when running
	 * tests in parallel TestContext.set("userId", 123);
	 * TestContext.remove("userId");
	 * 
	 */

	private static ThreadLocal<Map<String, Object>> context = ThreadLocal.withInitial(HashMap::new);

	public static void set(String key, Object value) {
		context.get().put(key, value);
	}

	public static Object get(String key) {
		return context.get().get(key);
	}

	public static void remove(String key) {
		context.get().remove(key);
	}

	public static void clear() {
		context.get().clear();
	}

}
