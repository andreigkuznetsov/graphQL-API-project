package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.client.model.GraphQlResponse;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class LogoutAccountNegativeTest extends BaseApiTest {

    @Test
    void shouldFailLogoutWithInvalidToken() {
        GraphQlResponse<String> response = authSteps.logoutAccount("invalid-token");

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}