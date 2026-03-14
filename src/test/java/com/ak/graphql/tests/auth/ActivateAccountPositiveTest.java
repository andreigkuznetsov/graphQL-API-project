package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class ActivateAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldActivateAccountSuccessfully() {
        var registration = TestDataFactory.validRegistrationInput();

        authSteps.registerAccountSuccessfully(registration);

        String mailbox = TestDataFactory.mailboxFromEmail(registration.getEmail());
        String activationToken = mailSteps.waitForActivationToken(registration.getLogin(), mailbox);

        var response = authSteps.activateAccountSuccessfully(activationToken, registration.getLogin());

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getActivateAccount()).isNotNull();
        Assertions.assertThat(response.getActivateAccount().getResource()).isNotNull();
        Assertions.assertThat(response.getActivateAccount().getResource().getLogin())
                .isEqualTo(registration.getLogin());
    }
}