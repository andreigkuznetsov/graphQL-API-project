package com.ak.graphql.tests.subscription;

import com.ak.graphql.api.subscription.UserSubscriptions;
import com.ak.graphql.base.BaseSubscriptionTest;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class UserLoginSubscriptionTest extends BaseSubscriptionTest {

    @Test
    void shouldReceiveUserLoginEventAfterSuccessfulLogin() {
        String operationId = null;

        try {
            var registration = registerAndActivateNewUser();

            graphQlWsClient.connect();

            operationId = graphQlWsClient.subscribe(
                    GraphQlRequest.builder()
                            .operationName("UserLogin")
                            .query(UserSubscriptions.userLogin())
                            .build()
            );

            var loginInput = TestDataFactory.validLoginInput(
                    registration.getLogin(),
                    registration.getPassword()
            );

            authSteps.loginAccountSuccessfully(loginInput);

            String dataMessage = graphQlWsClient.awaitNextDataMessage();

            Assertions.assertThat(dataMessage).contains("userLogin");
            Assertions.assertThat(dataMessage).contains(registration.getLogin());
        } finally {
            if (operationId != null) {
                graphQlWsClient.complete(operationId);
            }
            graphQlWsClient.disconnect();
        }
    }
}