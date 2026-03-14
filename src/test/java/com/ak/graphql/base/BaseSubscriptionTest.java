package com.ak.graphql.base;

import com.ak.graphql.client.GraphQlWsClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseSubscriptionTest extends BaseApiTest {

    protected GraphQlWsClient graphQlWsClient;

    @BeforeEach
    void subscriptionSetUp() {
        graphQlWsClient = new GraphQlWsClient();
    }

    @AfterEach
    void subscriptionTearDown() {
        if (graphQlWsClient != null) {
            graphQlWsClient.disconnect();
        }
    }
}