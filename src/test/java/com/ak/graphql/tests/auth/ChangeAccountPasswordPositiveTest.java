package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class ChangeAccountPasswordPositiveTest extends BaseApiTest {

    @Test
    void shouldChangePasswordSuccessfullyAndAllowReuseOfResetToken() {
        var registration = registerAndActivateNewUser();
        String resetToken = resetPasswordAndGetToken(registration);

        String firstNewPassword = TestDataFactory.newPassword();
        var firstChangeInput = TestDataFactory.validChangePasswordInput(registration, resetToken, firstNewPassword);

        var firstResponse = authSteps.changePasswordSuccessfully(firstChangeInput);

        Assertions.assertThat(firstResponse.getData().getChangeAccountPassword().getResource().getLogin())
                .isEqualTo(registration.getLogin());

        var loginWithFirstNewPassword = TestDataFactory.loginCredentials(registration.getLogin(), firstNewPassword);
        var loginResponse = authSteps.loginAccountSuccessfully(loginWithFirstNewPassword);
        Assertions.assertThat(loginResponse.getData().getLoginAccount().getToken()).isNotBlank();

        String secondNewPassword = firstNewPassword + "_2";
        var secondChangeInput = TestDataFactory.changePasswordInput(
                registration.getLogin(),
                resetToken,
                firstNewPassword,
                secondNewPassword
        );

        var secondResponse = authSteps.changePasswordSuccessfully(secondChangeInput);

        Assertions.assertThat(secondResponse.getData().getChangeAccountPassword().getResource().getLogin())
                .isEqualTo(registration.getLogin());

        authSteps.loginAccountSuccessfully(TestDataFactory.loginCredentials(registration.getLogin(), secondNewPassword));
    }
}

