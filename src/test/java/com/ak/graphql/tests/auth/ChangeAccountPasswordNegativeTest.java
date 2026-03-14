package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class ChangeAccountPasswordNegativeTest extends BaseApiTest {

    @Test
    void shouldFailChangePasswordWithInvalidResetToken() {
        var registration = registerAndActivateNewUser();

        var input = TestDataFactory.changePasswordInput(
                registration.getLogin(),
                TestDataFactory.invalidToken(),
                registration.getPassword(),
                TestDataFactory.newPassword()
        );

        var response = authSteps.changePassword(input);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}
