package com.ak.graphql.client.config;

import com.ak.graphql.config.PropertiesLoader;
import lombok.Getter;

@Getter
public class ApiConfig {

    private final String baseUrl;
    private final long timeoutMs;

    public ApiConfig() {
        this.baseUrl = PropertiesLoader.getRequired("api.base-url");
        this.timeoutMs = PropertiesLoader.getLong("api.timeout.ms", 30000);
    }
}