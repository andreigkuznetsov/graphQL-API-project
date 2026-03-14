package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class LoginAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldLoginAccountSuccessfully() {
        var registration = registerAndActivateNewUser();

        var loginInput = TestDataFactory.validLoginInput(
                registration.getLogin(),
                registration.getPassword()
        );

        var loginResponse = authSteps.loginAccountSuccessfully(loginInput);

        Assertions.assertThat(loginResponse).isNotNull();
        Assertions.assertThat(loginResponse.getLoginAccount()).isNotNull();
        Assertions.assertThat(loginResponse.getLoginAccount().getToken()).isNotBlank();
        Assertions.assertThat(loginResponse.getLoginAccount().getUser()).isNotNull();
        Assertions.assertThat(loginResponse.getLoginAccount().getUser().getResource()).isNotNull();
        Assertions.assertThat(loginResponse.getLoginAccount().getUser().getResource().getLogin())
                .isEqualTo(registration.getLogin());
    }
}