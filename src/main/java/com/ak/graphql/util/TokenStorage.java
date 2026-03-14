package com.ak.graphql.util;

public final class TokenStorage {

    private static final ThreadLocal<String> ACCESS_TOKEN = new ThreadLocal<>();
    private static final ThreadLocal<String> REFRESH_TOKEN = new ThreadLocal<>();

    private TokenStorage() {
    }

    public static void setAccessToken(String token) {
        ACCESS_TOKEN.set(token);
    }

    public static String getAccessToken() {
        return ACCESS_TOKEN.get();
    }

    public static void clearAccessToken() {
        ACCESS_TOKEN.remove();
    }

    public static void setRefreshToken(String token) {
        REFRESH_TOKEN.set(token);
    }

    public static String getRefreshToken() {
        return REFRESH_TOKEN.get();
    }

    public static void clearRefreshToken() {
        REFRESH_TOKEN.remove();
    }

    public static void clearAll() {
        clearAccessToken();
        clearRefreshToken();
    }
}