package com.ak.graphql.client;

import com.ak.graphql.client.config.ApiConfig;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.client.support.HeadersProvider;
import com.ak.graphql.util.JsonUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

public class GraphQlHttpClient {

    private final ApiConfig apiConfig;

    public GraphQlHttpClient() {
        this.apiConfig = new ApiConfig();
    }

    public GraphQlResponse<Map<String, Object>> execute(GraphQlRequest requestBody) {
        Response response = RestAssured
                .given()
                .headers(HeadersProvider.defaultJsonHeaders())
                .body(requestBody)
                .post(apiConfig.getBaseUrl())
                .then()
                .extract()
                .response();

        return JsonUtils.fromJson(response.asString(), GraphQlResponse.class);
    }

    public GraphQlResponse<Map<String, Object>> executeAuthorized(GraphQlRequest requestBody) {
        Response response = RestAssured
                .given()
                .headers(HeadersProvider.authorizedJsonHeaders())
                .body(requestBody)
                .post(apiConfig.getBaseUrl())
                .then()
                .extract()
                .response();

        return JsonUtils.fromJson(response.asString(), GraphQlResponse.class);
    }
}