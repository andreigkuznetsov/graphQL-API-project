package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.response.LoginAccountResponseData;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class LoginAccountNegativeTest extends BaseApiTest {

    @Test
    void shouldFailLoginWithWrongPassword() {
        var registration = registerAndActivateNewUser();

        var loginInput = TestDataFactory.loginCredentials(
                registration.getLogin(),
                "wrongPassword"
        );

        GraphQlResponse<LoginAccountResponseData> response = authSteps.loginAccount(loginInput);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }

    @Test
    void shouldFailLoginWithEmptyLogin() {
        var registration = registerAndActivateNewUser();

        var loginInput = TestDataFactory.loginCredentials(
                "",
                registration.getPassword()
        );

        GraphQlResponse<LoginAccountResponseData> response = authSteps.loginAccount(loginInput);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}