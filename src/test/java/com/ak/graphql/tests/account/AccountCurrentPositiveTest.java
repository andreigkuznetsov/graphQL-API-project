package com.ak.graphql.tests.account;

import com.ak.graphql.base.BaseApiTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("integration")
class AccountCurrentPositiveTest extends BaseApiTest {

    @Test
    void shouldReturnCurrentAccountSuccessfully() {
        var registration = registerAndActivateNewUser();
        String accessToken = loginAsActivatedUser(registration);

        accountSteps.accountCurrentSuccessfully(accessToken, registration.getLogin());
    }
}