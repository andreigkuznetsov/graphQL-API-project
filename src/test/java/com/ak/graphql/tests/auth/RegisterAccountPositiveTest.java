package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class RegisterAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldRegisterAccountSuccessfully() {
        var registration = TestDataFactory.validRegistration();

        var response = authSteps.registerAccountSuccessfully(registration);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getData().getRegisterAccount()).isNotNull();
        Assertions.assertThat(response.getData().getRegisterAccount().getId()).isNotBlank();
        Assertions.assertThat(response.getData().getRegisterAccount().getLogin()).isEqualTo(registration.getLogin());
    }
}