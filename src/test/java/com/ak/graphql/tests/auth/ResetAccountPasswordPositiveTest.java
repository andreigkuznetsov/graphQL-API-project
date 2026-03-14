package com.ak.graphql.tests.auth;

import com.ak.graphql.factory.TestDataFactory;
import com.ak.graphql.base.BaseApiTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class ResetAccountPasswordPositiveTest extends BaseApiTest {

    @Test
    void shouldStartResetPasswordFlowSuccessfully() {
        var registration = registerAndActivateNewUser();

        var input = TestDataFactory.validResetPasswordInput(registration);

        var response = authSteps.resetPasswordSuccessfully(input);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource().getLogin())
                .isEqualTo(registration.getLogin());

        String resetToken = mailSteps.waitForResetPasswordToken(registration.getLogin());
        Assertions.assertThat(resetToken).isNotBlank();
    }
}