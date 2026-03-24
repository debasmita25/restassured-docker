package com.debs.testutils;

import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.github.javafaker.Faker;
import com.google.common.base.Supplier;

public class PlaceholderResolver {
	
	private static final Faker faker = new Faker();

    public static String resolve(String input) {

        if (input == null) return null;

        input = replace(input, "\\$\\{random}", () -> faker.number().digits(5));
        input = replace(input, "\\$\\{uuid}", () -> UUID.randomUUID().toString());
        input = replace(input, "\\$\\{timestamp}", () -> String.valueOf(System.currentTimeMillis()));

        // ${env:KEY}
        Pattern pattern = Pattern.compile("\\$\\{env:(.*?)}");
        Matcher matcher = pattern.matcher(input);
        StringBuffer sb = new StringBuffer();

        while (matcher.find()) {
            String key = matcher.group(1);
            String value = System.getenv(key);

            if (value == null) {
                throw new RuntimeException("Missing env variable: " + key);
            }

            matcher.appendReplacement(sb, value);
        }
        matcher.appendTail(sb);

        return sb.toString();
    }

    private static String replace(String input, String regex, Supplier<String> supplier) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        StringBuffer sb = new StringBuffer();

        while (matcher.find()) {
            matcher.appendReplacement(sb, supplier.get());
        }
        matcher.appendTail(sb);

        return sb.toString();
    }

}
