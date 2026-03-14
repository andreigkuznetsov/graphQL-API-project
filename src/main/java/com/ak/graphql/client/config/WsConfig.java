package com.ak.graphql.client.config;

import com.ak.graphql.config.PropertiesLoader;
import lombok.Getter;

@Getter
public class WsConfig {

    private final String baseUrl;
    private final long connectTimeoutMs;
    private final long connectionInitTimeoutMs;
    private final long messageTimeoutMs;

    public WsConfig() {
        this.baseUrl = PropertiesLoader.getRequired("ws.base-url");
        this.connectTimeoutMs = PropertiesLoader.getLong("ws.connect.timeout.ms", 10000);
        this.connectionInitTimeoutMs = PropertiesLoader.getLong("ws.connection.init.timeout.ms", 10000);
        this.messageTimeoutMs = PropertiesLoader.getLong("ws.message.timeout.ms", 10000);
    }
}