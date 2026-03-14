package com.ak.graphql.client.support;

import com.ak.graphql.util.TokenStorage;

import java.util.LinkedHashMap;
import java.util.Map;

public final class HeadersProvider {

    private HeadersProvider() {
    }

    public static Map<String, String> defaultJsonHeaders() {
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json");
        return headers;
    }

    public static Map<String, String> authorizedJsonHeaders() {
        Map<String, String> headers = defaultJsonHeaders();
        String token = TokenStorage.getAccessToken();
        if (token != null && !token.isBlank()) {
            headers.put("Authorization", "Bearer " + token);
        }
        return headers;
    }

    public static Map<String, Object> wsConnectionInitPayload() {
        Map<String, Object> payload = new LinkedHashMap<>();
        String token = TokenStorage.getAccessToken();
        if (token != null && !token.isBlank()) {
            payload.put("Authorization", "Bearer " + token);
        }
        return payload;
    }
}