package com.automationexercise.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TestData {
    public static final String SIGNUP_USER_NAME = "Riya Sharma";
    public static final String FIRST_NAME = "Riya";
    public static final String LAST_NAME = "Sharma";
    public static final String PASSWORD = "Test@12345";
    public static final String ADDRESS = "221B Baker Street";
    public static final String COUNTRY = "India";
    public static final String STATE = "Maharashtra";
    public static final String CITY = "Pune";
    public static final String ZIPCODE = "411001";
    public static final String MOBILE_NUMBER = "9876543210";
    public static final String PRODUCT_SEARCH_TEXT = "dress";
    public static final String INVALID_PRODUCT_SEARCH_TEXT = "xyz-no-product";
    public static final String CARD_HOLDER_NAME = "Riya Sharma";
    public static final String CARD_NUMBER = "4111111111111111";
    public static final String CARD_CVC = "123";
    public static final String CARD_EXPIRY_MONTH = "12";
    public static final String CARD_EXPIRY_YEAR = "2030";

    private TestData() {
    }

    public static String uniqueEmail() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "riya.sharma." + timestamp + "@testmail.com";
    }
}
