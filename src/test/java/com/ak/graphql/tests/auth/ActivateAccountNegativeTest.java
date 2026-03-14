package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.response.ActivateAccountResponseData;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class ActivateAccountNegativeTest extends BaseApiTest {

    @Test
    void shouldFailActivateAccountWithInvalidToken() {
        GraphQlResponse<ActivateAccountResponseData> response = authSteps.activateAccount("00000000-0000-0000-0000-000000000000");

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}