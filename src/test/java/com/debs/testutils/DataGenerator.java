package com.debs.testutils;

import com.github.javafaker.Faker;

public class DataGenerator {

	// Thread-safe Faker instance
	private static final ThreadLocal<Faker> faker = ThreadLocal.withInitial(Faker::new);

	// Getter method
	public static Faker getFaker() {
		return faker.get();
	}

	// Optional: cleanup (good practice for long-running tests)
	public static void remove() {
		faker.remove();
	}
}
