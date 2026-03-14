package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class UpdateAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldUpdateCurrentAccountSuccessfully() {
        var registration = registerAndActivateNewUser();
        String accessToken = loginAsActivatedUser(registration);
        var input = TestDataFactory.validUpdateUserInput(registration);

        var response = authSteps.updateAccountSuccessfully(accessToken, input);

        Assertions.assertThat(response.getData().getUpdateAccount().getResource().getLogin())
                .isEqualTo(registration.getLogin());
        Assertions.assertThat(response.getData().getUpdateAccount().getResource().getName())
                .isEqualTo(input.getName());
        Assertions.assertThat(response.getData().getUpdateAccount().getResource().getLocation())
                .isEqualTo(input.getLocation());
        Assertions.assertThat(response.getData().getUpdateAccount().getResource().getIcq())
                .isEqualTo(input.getIcq());
        Assertions.assertThat(response.getData().getUpdateAccount().getResource().getSkype())
                .isEqualTo(input.getSkype());
        Assertions.assertThat(response.getData().getUpdateAccount().getResource().getStatus())
                .isEqualTo(input.getStatus());

        var currentAccountResponse = accountSteps.accountCurrentSuccessfully(accessToken, registration.getLogin());
        Assertions.assertThat(currentAccountResponse.getData().getAccountCurrent().getResource().getName())
                .isEqualTo(input.getName());
        Assertions.assertThat(currentAccountResponse.getData().getAccountCurrent().getResource().getLocation())
                .isEqualTo(input.getLocation());
        Assertions.assertThat(currentAccountResponse.getData().getAccountCurrent().getResource().getIcq())
                .isEqualTo(input.getIcq());
        Assertions.assertThat(currentAccountResponse.getData().getAccountCurrent().getResource().getSkype())
                .isEqualTo(input.getSkype());
        Assertions.assertThat(currentAccountResponse.getData().getAccountCurrent().getResource().getStatus())
                .isEqualTo(input.getStatus());
    }
}
