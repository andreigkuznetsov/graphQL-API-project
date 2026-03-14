package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class ResetAccountPasswordNegativeTest extends BaseApiTest {

    @Test
    void shouldFailResetPasswordWithWrongEmail() {
        var registration = registerAndActivateNewUser();

        var input = TestDataFactory.resetPasswordInput(
                registration.getLogin(),
                "wrong_" + registration.getEmail()
        );

        var response = authSteps.resetPassword(input);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}

