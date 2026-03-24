package com.debs.utils;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvReader {

    public static String getToken() {

        Dotenv dotenv = Dotenv.load();

        String authToken = dotenv.get("authToken");
        //String baseUrl = dotenv.get("BASE_URL");

//        System.out.println(authToken);
//        System.out.println(baseUrl);
        return authToken!=null?authToken:"Not Present";
    }
}
