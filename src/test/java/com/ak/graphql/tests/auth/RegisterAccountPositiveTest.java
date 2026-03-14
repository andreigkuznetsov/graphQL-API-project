package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class RegisterAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldRegisterAccountSuccessfully() {
        var registration = TestDataFactory.validRegistrationInput();

        var response = authSteps.registerAccountSuccessfully(registration);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getRegisterAccount()).isNotNull();
        Assertions.assertThat(response.getRegisterAccount().getId()).isNotBlank();
        Assertions.assertThat(response.getRegisterAccount().getLogin()).isEqualTo(registration.getLogin());
    }
}