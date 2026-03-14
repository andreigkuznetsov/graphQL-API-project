package com.ak.graphql.client.config;

import lombok.Getter;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@Getter
public class WsConfig {

    private final String baseUrl;
    private final long connectionInitTimeoutMs;

    public WsConfig() {
        Properties properties = loadProperties();
        this.baseUrl = properties.getProperty("ws.base-url");
        this.connectionInitTimeoutMs = Long.parseLong(
                properties.getProperty("ws.connection-init-timeout.ms", "10000")
        );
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