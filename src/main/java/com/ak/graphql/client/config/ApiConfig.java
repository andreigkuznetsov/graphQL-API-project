package com.ak.graphql.client.config;

import lombok.Getter;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@Getter
public class ApiConfig {

    private final String baseUrl;
    private final long timeoutMs;

    public ApiConfig() {
        Properties properties = loadProperties();
        this.baseUrl = properties.getProperty("api.base-url");
        this.timeoutMs = Long.parseLong(properties.getProperty("api.timeout.ms", "30000"));
    }

    private Properties loadProperties() {
        try (InputStream inputStream = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream("application.properties")) {

            Properties properties = new Properties();
            if (inputStream != null) {
                properties.load(inputStream);
            }
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load application.properties", e);
        }
    }
}