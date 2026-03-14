package com.ak.graphql.tests.auth;

import com.ak.graphql.dto.auth.ChangeEmailInput;
import com.ak.graphql.factory.TestDataFactory;
import com.ak.graphql.base.BaseApiTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class ChangeAccountEmailNegativeTest extends BaseApiTest {

    @Test
    void shouldFailChangeAccountEmailWithWrongPassword() {
        var registration = registerAndActivateNewUser();

        ChangeEmailInput input = TestDataFactory.changeEmailInput(
                registration.getLogin(),
                "wrongPassword",
                "new_" + registration.getEmail()
        );

        var response = authSteps.changeAccountEmail(input);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}