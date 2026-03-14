package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class ActivateAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldActivateAccountSuccessfully() {
        var registration = TestDataFactory.validRegistration();

        authSteps.registerAccountSuccessfully(registration);

        String activationToken = mailSteps.waitForActivationToken(registration.getLogin());

        var response = authSteps.activateAccountSuccessfully(activationToken, registration.getLogin());

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount()).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount().getResource().getLogin())
                .isEqualTo(registration.getLogin());
    }
}