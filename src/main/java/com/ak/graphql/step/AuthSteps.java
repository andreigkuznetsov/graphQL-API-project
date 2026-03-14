package com.ak.graphql.step;

import com.ak.graphql.assertion.GraphQlAssertions;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.auth.ChangePasswordInput;
import com.ak.graphql.dto.auth.LoginCredentialsInput;
import com.ak.graphql.dto.auth.RegistrationInput;
import com.ak.graphql.dto.auth.ResetPasswordInput;
import com.ak.graphql.dto.response.ActivateAccountResponseData;
import com.ak.graphql.dto.response.ChangePasswordResponseData;
import com.ak.graphql.dto.response.LoginAccountResponseData;
import com.ak.graphql.dto.response.RegisterAccountResponseData;
import com.ak.graphql.dto.response.ResetPasswordResponseData;
import com.ak.graphql.service.AuthService;
import org.assertj.core.api.Assertions;

public class AuthSteps {

    private final AuthService authService;

    public AuthSteps() {
        this.authService = new AuthService();
    }

    public GraphQlResponse<RegisterAccountResponseData> registerAccount(RegistrationInput registrationInput) {
        return authService.registerAccount(registrationInput);
    }

    public RegisterAccountResponseData registerAccountSuccessfully(RegistrationInput registrationInput) {
        GraphQlResponse<RegisterAccountResponseData> response = authService.registerAccount(registrationInput);

        GraphQlAssertions.assertNoErrors(response);
        GraphQlAssertions.assertDataPresent(response);

        Assertions.assertThat(response.getData().getRegisterAccount()).isNotNull();
        Assertions.assertThat(response.getData().getRegisterAccount().getId()).isNotBlank();
        Assertions.assertThat(response.getData().getRegisterAccount().getLogin()).isEqualTo(registrationInput.getLogin());

        return response.getData();
    }

    public GraphQlResponse<RegisterAccountResponseData> registerAccountIgnoringGraphQlErrors(RegistrationInput registrationInput) {
        return authService.registerAccount(registrationInput);
    }

    public GraphQlResponse<ActivateAccountResponseData> activateAccount(String activationToken) {
        return authService.activateAccount(activationToken);
    }

    public ActivateAccountResponseData activateAccountSuccessfully(String activationToken, String expectedLogin) {
        GraphQlResponse<ActivateAccountResponseData> response = authService.activateAccount(activationToken);

        GraphQlAssertions.assertNoErrors(response);
        GraphQlAssertions.assertDataPresent(response);

        Assertions.assertThat(response.getData().getActivateAccount()).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount().getResource().getLogin()).isEqualTo(expectedLogin);

        return response.getData();
    }

    public GraphQlResponse<LoginAccountResponseData> loginAccount(LoginCredentialsInput loginCredentialsInput) {
        return authService.loginAccount(loginCredentialsInput);
    }

    public LoginAccountResponseData loginAccountSuccessfully(LoginCredentialsInput loginCredentialsInput) {
        GraphQlResponse<LoginAccountResponseData> response = authService.loginAccount(loginCredentialsInput);

        GraphQlAssertions.assertNoErrors(response);
        GraphQlAssertions.assertDataPresent(response);

        Assertions.assertThat(response.getData().getLoginAccount()).isNotNull();
        Assertions.assertThat(response.getData().getLoginAccount().getToken()).isNotBlank();
        Assertions.assertThat(response.getData().getLoginAccount().getUser()).isNotNull();
        Assertions.assertThat(response.getData().getLoginAccount().getUser().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getLoginAccount().getUser().getResource().getLogin())
                .isEqualTo(loginCredentialsInput.getLogin());

        return response.getData();
    }

    public GraphQlResponse<String> logoutAccount(String accessToken) {
        return authService.logoutAccount(accessToken);
    }

    public String logoutAccountSuccessfully(String accessToken) {
        GraphQlResponse<String> response = authService.logoutAccount(accessToken);

        GraphQlAssertions.assertNoErrors(response);
        Assertions.assertThat(response.getData()).isEqualTo("OK");

        return response.getData();
    }

    public GraphQlResponse<ResetPasswordResponseData> resetAccountPassword(ResetPasswordInput resetPasswordInput) {
        return authService.resetAccountPassword(resetPasswordInput);
    }

    public ResetPasswordResponseData resetAccountPasswordSuccessfully(ResetPasswordInput resetPasswordInput) {
        GraphQlResponse<ResetPasswordResponseData> response = authService.resetAccountPassword(resetPasswordInput);

        GraphQlAssertions.assertNoErrors(response);
        GraphQlAssertions.assertDataPresent(response);

        Assertions.assertThat(response.getData().getResetAccountPassword()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource().getLogin())
                .isEqualTo(resetPasswordInput.getLogin());

        return response.getData();
    }

    public GraphQlResponse<ChangePasswordResponseData> changeAccountPassword(ChangePasswordInput changePasswordInput) {
        return authService.changeAccountPassword(changePasswordInput);
    }

    public ChangePasswordResponseData changeAccountPasswordSuccessfully(ChangePasswordInput changePasswordInput) {
        GraphQlResponse<ChangePasswordResponseData> response = authService.changeAccountPassword(changePasswordInput);

        GraphQlAssertions.assertNoErrors(response);
        GraphQlAssertions.assertDataPresent(response);

        Assertions.assertThat(response.getData().getChangeAccountPassword()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword().getResource().getLogin())
                .isEqualTo(changePasswordInput.getLogin());

        return response.getData();
    }
}