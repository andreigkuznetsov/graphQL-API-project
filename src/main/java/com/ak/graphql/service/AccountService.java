package com.ak.graphql.service;

import com.ak.graphql.api.query.AccountQueries;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.query.PagingQueryInput;
import com.ak.graphql.dto.response.AccountCurrentResponseData;
import com.ak.graphql.dto.response.AccountsResponseData;
import com.ak.graphql.service.base.BaseGraphQlService;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.Map;

public class AccountService extends BaseGraphQlService {

    public GraphQlResponse<AccountCurrentResponseData> getCurrentAccount(String accessToken) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("AccountCurrent")
                .query(AccountQueries.ACCOUNT_CURRENT)
                .variables(Map.of("accessToken", accessToken))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<AccountCurrentResponseData>>() {}
        );
    }

    public GraphQlResponse<AccountsResponseData> getAccounts(
            PagingQueryInput paging,
            boolean withInactive
    ) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("Accounts")
                .query(AccountQueries.ACCOUNTS)
                .variables(Map.of(
                        "paging", paging,
                        "withInactive", withInactive
                ))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<AccountsResponseData>>() {}
        );
    }
}