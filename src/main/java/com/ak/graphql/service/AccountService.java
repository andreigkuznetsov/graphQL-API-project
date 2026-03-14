package com.ak.graphql.service;

import com.ak.graphql.api.query.AccountQueries;
import com.ak.graphql.client.GraphQlHttpClient;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.response.AccountCurrentResponseData;
import com.ak.graphql.dto.response.AccountsResponseData;
import com.ak.graphql.util.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.HashMap;
import java.util.Map;

public class AccountService {

    private final GraphQlHttpClient graphQlHttpClient;

    public AccountService() {
        this.graphQlHttpClient = new GraphQlHttpClient();
    }

    public GraphQlResponse<AccountCurrentResponseData> accountCurrent(String accessToken) {
        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("AccountCurrent")
                        .query(AccountQueries.accountCurrent())
                        .variables(Map.of("accessToken", accessToken))
                        .build()
        );

        return mapResponse(response, new TypeReference<>() {});
    }

    public GraphQlResponse<AccountsResponseData> accounts(Integer skip, Integer number, Integer size, boolean withInactive) {
        Map<String, Object> paging = new HashMap<>();
        if (skip != null) {
            paging.put("skip", skip);
        }
        if (number != null) {
            paging.put("number", number);
        }
        if (size != null) {
            paging.put("size", size);
        }

        Map<String, Object> variables = new HashMap<>();
        variables.put("withInactive", withInactive);
        variables.put("paging", paging.isEmpty() ? null : paging);

        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("Accounts")
                        .query(AccountQueries.accounts())
                        .variables(variables)
                        .build()
        );

        return mapResponse(response, new TypeReference<>() {});
    }

    private <T> GraphQlResponse<T> mapResponse(GraphQlResponse<Map<String, Object>> source, TypeReference<T> dataTypeReference) {
        GraphQlResponse<T> target = new GraphQlResponse<>();
        target.setErrors(source.getErrors());

        if (source.getData() != null) {
            String dataJson = JsonUtils.toJson(source.getData());
            T mappedData = JsonUtils.fromJson(dataJson, dataTypeReference);
            target.setData(mappedData);
        }

        return target;
    }
}