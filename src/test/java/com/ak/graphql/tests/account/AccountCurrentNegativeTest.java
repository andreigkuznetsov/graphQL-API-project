package com.ak.graphql.tests.account;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.response.AccountCurrentResponseData;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class AccountCurrentNegativeTest extends BaseApiTest {

    @Test
    void shouldFailAccountCurrentWithInvalidToken() {
        GraphQlResponse<AccountCurrentResponseData> response = accountSteps.accountCurrent("invalid-token");

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}