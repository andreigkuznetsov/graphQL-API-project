package com.ak.graphql.base;

import com.ak.graphql.client.GraphQlHttpClient;
import com.ak.graphql.dto.auth.LoginCredentialsInput;
import com.ak.graphql.dto.auth.RegistrationInput;
import com.ak.graphql.factory.TestDataFactory;
import com.ak.graphql.step.AccountSteps;
import com.ak.graphql.step.AuthSteps;
import com.ak.graphql.step.MailSteps;
import com.ak.graphql.util.TokenStorage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseApiTest {

    protected GraphQlHttpClient graphQlHttpClient;
    protected AuthSteps authSteps;
    protected AccountSteps accountSteps;
    protected MailSteps mailSteps;

    @BeforeEach
    void setUp() {
        graphQlHttpClient = new GraphQlHttpClient();
        authSteps = new AuthSteps();
        accountSteps = new AccountSteps();
        mailSteps = new MailSteps();
        TokenStorage.clearAll();
    }

    @AfterEach
    void tearDown() {
        TokenStorage.clearAll();
    }

    protected RegistrationInput registerAndActivateNewUser() {
        RegistrationInput registration = TestDataFactory.validRegistrationInput();

        authSteps.registerAccountSuccessfully(registration);

        String mailbox = TestDataFactory.mailboxFromEmail(registration.getEmail());
        String activationToken = mailSteps.waitForActivationToken(registration.getLogin(), mailbox);

        authSteps.activateAccountSuccessfully(activationToken, registration.getLogin());

        return registration;
    }

    protected String loginAsActivatedUser(RegistrationInput registration) {
        LoginCredentialsInput loginInput = TestDataFactory.validLoginInput(
                registration.getLogin(),
                registration.getPassword()
        );

        return authSteps.loginAccountSuccessfully(loginInput)
                .getLoginAccount()
                .getToken();
    }
}