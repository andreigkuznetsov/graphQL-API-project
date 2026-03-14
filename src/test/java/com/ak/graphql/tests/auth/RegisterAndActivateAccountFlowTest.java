package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.junit.jupiter.api.Tag;

@Tag("integration")
@Tag("e2e")
class RegisterAndActivateAccountFlowTest extends BaseApiTest {

    private static final Logger log = LoggerFactory.getLogger(RegisterAndActivateAccountFlowTest.class);

    @Test
    void shouldRegisterAndActivateAccountEvenIfRegisterReturnsGraphQlError() {
        var registration = TestDataFactory.validRegistration();

        var registerResponse = authSteps.registerAccountAllowingKnownBackendIssue(registration);

        Assertions.assertThat(registerResponse).isNotNull();
        if (registerResponse.getErrors() != null && !registerResponse.getErrors().isEmpty()) {
            log.info("REGISTER GRAPHQL ERRORS: {}", registerResponse.getErrors());
        }

        String activationToken = mailSteps.waitForActivationToken(registration.getLogin());

        Assertions.assertThat(activationToken).isNotBlank();

        var activateResponse = authSteps.activateAccountSuccessfully(activationToken, registration.getLogin());

        Assertions.assertThat(activateResponse).isNotNull();
        Assertions.assertThat(activateResponse.getData().getActivateAccount()).isNotNull();
        Assertions.assertThat(activateResponse.getData().getActivateAccount().getResource()).isNotNull();
        Assertions.assertThat(activateResponse.getData().getActivateAccount().getResource().getLogin())
                .isEqualTo(registration.getLogin());
    }
}