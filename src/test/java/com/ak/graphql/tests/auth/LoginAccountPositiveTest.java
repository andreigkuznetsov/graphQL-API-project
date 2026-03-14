package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class LoginAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldLoginAccountSuccessfully() {
        var registration = registerAndActivateNewUser();

        var loginInput = TestDataFactory.validLoginCredentials(registration);

        var loginResponse = authSteps.loginAccountSuccessfully(loginInput);

        Assertions.assertThat(loginResponse).isNotNull();
        Assertions.assertThat(loginResponse.getData().getLoginAccount()).isNotNull();
        Assertions.assertThat(loginResponse.getData().getLoginAccount().getToken()).isNotBlank();
        Assertions.assertThat(loginResponse.getData().getLoginAccount().getUser()).isNotNull();
        Assertions.assertThat(loginResponse.getData().getLoginAccount().getUser().getResource()).isNotNull();
        Assertions.assertThat(loginResponse.getData().getLoginAccount().getUser().getResource().getLogin())
                .isEqualTo(registration.getLogin());
    }
}