package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.response.RegisterAccountResponseData;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class RegisterAccountNegativeTest extends BaseApiTest {

    @Test
    void shouldFailRegisterAccountWithEmptyLogin() {
        var registration = TestDataFactory.registrationWithLogin("");

        GraphQlResponse<RegisterAccountResponseData> response = authSteps.registerAccount(registration);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }

    @Test
    void shouldFailRegisterAccountWithInvalidEmail() {
        var registration = TestDataFactory.registrationWithEmail("invalid-email");

        GraphQlResponse<RegisterAccountResponseData> response = authSteps.registerAccount(registration);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }

    @Test
    void shouldFailRegisterAccountWithEmptyPassword() {
        var registration = TestDataFactory.registrationWithPassword("");

        GraphQlResponse<RegisterAccountResponseData> response = authSteps.registerAccount(registration);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }

    @Test
    void shouldFailRegisterAccountWhenLoginAndEmailAlreadyTaken() {
        var registration = TestDataFactory.validRegistration();

        authSteps.registerAccountSuccessfully(registration);

        GraphQlResponse<RegisterAccountResponseData> duplicateResponse = authSteps.registerAccount(registration);

        Assertions.assertThat(duplicateResponse).isNotNull();
        Assertions.assertThat(duplicateResponse.getErrors()).isNotNull().isNotEmpty();
    }
}