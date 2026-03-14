package com.ak.graphql.util;

import java.security.SecureRandom;
import java.util.UUID;

public final class RandomDataUtils {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String ALPHANUMERIC = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private RandomDataUtils() {
    }

    public static String randomEmail() {
        return "user_" + UUID.randomUUID() + "@mail.com";
    }

    public static String randomPassword() {
        return "Pwd!" + randomAlphaNumeric(10) + "9";
    }

    public static String randomAlphaNumeric(int length) {
        StringBuilder builder = new StringBuilder(length);
        for (int index = 0; index < length; index++) {
            int randomIndex = RANDOM.nextInt(ALPHANUMERIC.length());
            builder.append(ALPHANUMERIC.charAt(randomIndex));
        }
        return builder.toString();
    }

    public static String randomOperationId() {
        return UUID.randomUUID().toString();
    }
}