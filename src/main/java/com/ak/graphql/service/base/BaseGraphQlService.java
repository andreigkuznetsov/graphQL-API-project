package com.ak.graphql.service.base;

import com.ak.graphql.client.GraphQlHttpClient;

public abstract class BaseGraphQlService {

    protected final GraphQlHttpClient graphQlHttpClient;

    protected BaseGraphQlService() {
        this.graphQlHttpClient = new GraphQlHttpClient();
    }
}