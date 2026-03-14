package com.ak.graphql.tests.auth;

import com.ak.graphql.base.BaseApiTest;
import com.ak.graphql.factory.TestDataFactory;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class UpdateAccountNegativeTest extends BaseApiTest {

    @Test
    void shouldFailUpdateAccountWithInvalidToken() {
        var registration = registerAndActivateNewUser();
        var input = TestDataFactory.validUpdateUserInput(registration);

        var response = authSteps.updateAccount("invalid-token", input);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNotNull().isNotEmpty();
    }
}
