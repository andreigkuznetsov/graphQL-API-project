package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import org.junit.jupiter.api.Test;

class LogoutAccountPositiveTest extends BaseApiTest {

    @Test
    void shouldLogoutAccountSuccessfully() {
        var registration = registerAndActivateNewUser();
        String accessToken = loginAsActivatedUser(registration);

        authSteps.logoutAccountSuccessfully(accessToken);
    }
}