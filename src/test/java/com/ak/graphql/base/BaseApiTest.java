package com.ak.graphql.base;

import com.ak.graphql.dto.auth.RegistrationInput;
import com.ak.graphql.factory.TestDataFactory;
import com.ak.graphql.step.AuthSteps;
import com.ak.graphql.step.MailSteps;
import com.ak.graphql.util.TokenStorage;
import org.junit.jupiter.api.AfterEach;
import com.ak.graphql.dto.auth.LoginCredentialsInput;
import com.ak.graphql.dto.response.LoginAccountResponseData;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.step.AccountSteps;

public abstract class BaseApiTest {

    protected final AuthSteps authSteps = new AuthSteps();
    protected final MailSteps mailSteps = new MailSteps();
    protected final AccountSteps accountSteps = new AccountSteps();

    protected RegistrationInput registerNewUser() {
        RegistrationInput registration = TestDataFactory.validRegistration();
        authSteps.registerAccountSuccessfully(registration);
        return registration;
    }

    protected RegistrationInput registerAndActivateNewUser() {
        RegistrationInput registration = registerNewUser();

        String activationToken = mailSteps.waitForActivationToken(registration.getLogin());
        authSteps.activateAccountSuccessfully(activationToken, registration.getLogin());

        return registration;
    }

    protected String resetPasswordAndGetToken(RegistrationInput registration) {
        authSteps.resetPasswordSuccessfully(TestDataFactory.validResetPasswordInput(registration));
        return mailSteps.waitForResetPasswordToken(registration.getLogin());
    }

    protected String loginAsActivatedUser(RegistrationInput registration) {
        LoginCredentialsInput credentials = TestDataFactory.validLoginCredentials(registration);

        GraphQlResponse<LoginAccountResponseData> response =
                authSteps.loginAccountSuccessfully(credentials);

        return response.getData().getLoginAccount().getToken();
    }

    @AfterEach
    void cleanupTokenStorage() {
        TokenStorage.clearAll();
    }
}