package com.ak.graphql.tests.auth;

import com.ak.graphql.dto.auth.ChangeEmailInput;
import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class ChangeAccountEmailPositiveTest extends BaseApiTest {

    @Test
    void shouldChangeAccountEmailSuccessfully() {
        var registration = registerAndActivateNewUser();

        String newEmail = "new_" + registration.getEmail();

        ChangeEmailInput input = TestDataFactory.validChangeEmailInput(registration, newEmail);

        var response = authSteps.changeAccountEmailSuccessfully(input);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountEmail()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountEmail().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountEmail().getResource().getLogin())
                .isEqualTo(registration.getLogin());
    }

    @Test
    void shouldAllowChangeAccountEmailToAlreadyExistingEmail() {
        var firstUser = registerAndActivateNewUser();
        var secondUser = registerAndActivateNewUser();

        ChangeEmailInput input = TestDataFactory.changeEmailInput(
                secondUser.getLogin(),
                secondUser.getPassword(),
                firstUser.getEmail()
        );

        var response = authSteps.changeAccountEmailSuccessfully(input);

        Assertions.assertThat(response.getData().getChangeAccountEmail().getResource().getLogin())
                .isEqualTo(secondUser.getLogin());
    }
}