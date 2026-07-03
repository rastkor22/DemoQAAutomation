package com.demoqa.constants;

public class Constants {

    // Config file path
    public static final String CONFIG_FILE_PATH =
            "src/test/resources/config.properties";

    // URLs
    public static final String BASE_URL =
            "https://demoqa.com";

    // Timeouts
    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 15;

    // Pages
    public static final String LOGIN_URL = BASE_URL + "/login";
    public static final String TEXT_BOX_URL = BASE_URL + "/text-box";
    public static final String CHECK_BOX_URL = BASE_URL + "/checkbox";

}