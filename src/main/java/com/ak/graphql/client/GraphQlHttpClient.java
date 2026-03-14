package com.ak.graphql.client;

import com.ak.graphql.client.config.ApiConfig;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.client.support.HeadersProvider;
import com.ak.graphql.util.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import io.restassured.RestAssured;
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
        return executeInternal(requestBody, HeadersProvider.defaultJsonHeaders(), false);
    }

    public GraphQlResponse<Map<String, Object>> executeAuthorized(GraphQlRequest requestBody) {
        return executeInternal(requestBody, HeadersProvider.authorizedJsonHeaders(), true);
    }

    private GraphQlResponse<Map<String, Object>> executeInternal(
            GraphQlRequest requestBody,
            Map<String, String> headers,
            boolean authorized
    ) {
        String requestJson = JsonUtils.toJson(requestBody);

        log.info("GraphQL {}request: operationName={}, url={}",
                authorized ? "authorized " : "",
                requestBody.getOperationName(),
                apiConfig.getBaseUrl());
        log.debug("GraphQL request headers: {}", headers);
        log.debug("GraphQL request body: {}", requestJson);

        Response response = RestAssured
                .given()
                .headers(headers)
                .body(requestJson)
                .post(apiConfig.getBaseUrl())
                .then()
                .extract()
                .response();

        String responseJson = response.asString();

        log.info("GraphQL response: operationName={}, statusCode={}",
                requestBody.getOperationName(),
                response.statusCode());
        log.debug("GraphQL response body: {}", responseJson);

        return JsonUtils.fromJson(
                responseJson,
                new TypeReference<GraphQlResponse<Map<String, Object>>>() {}
        );
    }
}