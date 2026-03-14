package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class LogoutAllAccountNegativeTest extends BaseApiTest {

    @Test
    void shouldFailLogoutAllWithInvalidToken() {
        var response = authSteps.logoutAllAccount("invalid-token");

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}
