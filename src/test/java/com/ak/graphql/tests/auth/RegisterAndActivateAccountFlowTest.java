package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class RegisterAndActivateAccountFlowTest extends BaseApiTest {

    @Test
    void shouldRegisterAndActivateAccountEvenIfRegisterReturnsGraphQlError() {
        var registration = TestDataFactory.validRegistrationInput();

        var registerResponse = authSteps.registerAccountIgnoringGraphQlErrors(registration);

        Assertions.assertThat(registerResponse).isNotNull();
        if (registerResponse.getErrors() != null && !registerResponse.getErrors().isEmpty()) {
            System.out.println("REGISTER GRAPHQL ERRORS: " + registerResponse.getErrors());
        }

        String mailbox = TestDataFactory.mailboxFromEmail(registration.getEmail());
        String activationToken = mailSteps.waitForActivationToken(registration.getLogin(), mailbox);

        Assertions.assertThat(activationToken).isNotBlank();

        var activateResponse = authSteps.activateAccountSuccessfully(activationToken, registration.getLogin());

        Assertions.assertThat(activateResponse).isNotNull();
        Assertions.assertThat(activateResponse.getActivateAccount()).isNotNull();
        Assertions.assertThat(activateResponse.getActivateAccount().getResource()).isNotNull();
        Assertions.assertThat(activateResponse.getActivateAccount().getResource().getLogin())
                .isEqualTo(registration.getLogin());
    }
}