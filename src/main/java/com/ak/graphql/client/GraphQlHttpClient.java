package com.ak.graphql.client;

import com.ak.graphql.client.config.ApiConfig;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.client.support.HeadersProvider;
import com.ak.graphql.util.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class GraphQlHttpClient {

    private static final Logger log = LoggerFactory.getLogger(GraphQlHttpClient.class);

    private final ApiConfig apiConfig;

    public GraphQlHttpClient() {
        this.apiConfig = new ApiConfig();
    }

    public GraphQlResponse<Map<String, Object>> execute(GraphQlRequest requestBody) {
        return executeInternal(
                requestBody,
                HeadersProvider.defaultJsonHeaders(),
                false,
                new TypeReference<GraphQlResponse<Map<String, Object>>>() {}
        );
    }

    public GraphQlResponse<Map<String, Object>> executeAuthorized(GraphQlRequest requestBody) {
        return executeInternal(
                requestBody,
                HeadersProvider.authorizedJsonHeaders(),
                true,
                new TypeReference<GraphQlResponse<Map<String, Object>>>() {}
        );
    }

    public <T> GraphQlResponse<T> execute(GraphQlRequest requestBody, TypeReference<GraphQlResponse<T>> typeReference) {
        return executeInternal(
                requestBody,
                HeadersProvider.defaultJsonHeaders(),
                false,
                typeReference
        );
    }

    public <T> GraphQlResponse<T> executeAuthorized(GraphQlRequest requestBody, TypeReference<GraphQlResponse<T>> typeReference) {
        return executeInternal(
                requestBody,
                HeadersProvider.authorizedJsonHeaders(),
                true,
                typeReference
        );
    }

    private <T> GraphQlResponse<T> executeInternal(
            GraphQlRequest requestBody,
            Map<String, String> headers,
            boolean authorized,
            TypeReference<GraphQlResponse<T>> typeReference
    ) {
        String requestJson = JsonUtils.toJson(requestBody);
        long startedAt = System.currentTimeMillis();

        log.info("GraphQL {}request: operationName={}, url={}",
                authorized ? "authorized " : "",
                requestBody.getOperationName(),
                apiConfig.getBaseUrl());
        log.debug("GraphQL request headers: {}", headers);
        log.debug("GraphQL request body: {}", requestJson);

        Response response = RestAssured
                .given()
                .config(RestAssured.config().httpClient(
                        HttpClientConfig.httpClientConfig()
                                .setParam("http.connection.timeout", (int) apiConfig.getTimeoutMs())
                                .setParam("http.socket.timeout", (int) apiConfig.getTimeoutMs())
                                .setParam("http.connection-manager.timeout", (long) apiConfig.getTimeoutMs())
                ))
                .headers(headers)
                .body(requestJson)
                .post(apiConfig.getBaseUrl())
                .then()
                .extract()
                .response();

        long durationMs = System.currentTimeMillis() - startedAt;
        String responseJson = response.asString();

        log.info("GraphQL response: operationName={}, statusCode={}, durationMs={}",
                requestBody.getOperationName(),
                response.statusCode(),
                durationMs);
        log.debug("GraphQL response body: {}", responseJson);

        if (responseJson == null || responseJson.isBlank()) {
            throw new IllegalStateException("Empty GraphQL response body for operation: " + requestBody.getOperationName());
        }

        try {
            return JsonUtils.fromJson(responseJson, typeReference);
        } catch (Exception e) {
            log.error("Failed to deserialize GraphQL response for operationName={}, rawBody={}",
                    requestBody.getOperationName(), responseJson, e);
            throw e;
        }
    }
}