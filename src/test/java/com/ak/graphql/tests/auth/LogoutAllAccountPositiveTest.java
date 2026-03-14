package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.response.AccountCurrentResponseData;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class LogoutAllAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldLogoutAllSessionsExceptCurrentOne() {
        var registration = registerAndActivateNewUser();

        String currentToken = loginAsActivatedUser(registration);
        String secondToken = loginAsActivatedUser(registration);

        var response = authSteps.logoutAllAccountSuccessfully(currentToken);
        Assertions.assertThat(response.getData().getLogoutAllAccount()).isEqualTo("OK");

        accountSteps.accountCurrentSuccessfully(currentToken, registration.getLogin());

        GraphQlResponse<AccountCurrentResponseData> secondSessionResponse = accountSteps.accountCurrent(secondToken);
        Assertions.assertThat(secondSessionResponse).isNotNull();
        Assertions.assertThat(secondSessionResponse.getErrors()).isNotNull().isNotEmpty();
    }
}