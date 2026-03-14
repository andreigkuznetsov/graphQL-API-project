package com.ak.graphql.client.config;

import lombok.Getter;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@Getter
public class MailConfig {

    private final String baseUrl;
    private final long timeoutMs;
    private final int defaultLimit;

    public MailConfig() {
        Properties properties = loadProperties();
        this.baseUrl = properties.getProperty("mail.base-url");
        this.timeoutMs = Long.parseLong(properties.getProperty("mail.timeout.ms", "30000"));
        this.defaultLimit = Integer.parseInt(properties.getProperty("mail.default-limit", "50"));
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