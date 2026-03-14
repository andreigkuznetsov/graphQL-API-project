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
import com.ak.graphql.dto.response.LogoutAccountResponseData;
import com.ak.graphql.dto.response.RegisterAccountResponseData;
import com.ak.graphql.dto.response.ResetPasswordResponseData;
import com.ak.graphql.service.AuthService;
import org.assertj.core.api.Assertions;

public class AuthSteps {

    private final AuthService authService;

    public AuthSteps() {
        this.authService = new AuthService();
    }

    public GraphQlResponse<RegisterAccountResponseData> registerAccount(RegistrationInput input) {
        return authService.registerAccount(input);
    }

    public GraphQlResponse<RegisterAccountResponseData> registerAccountSuccessfully(RegistrationInput input) {
        GraphQlResponse<RegisterAccountResponseData> response = authService.registerAccount(input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getRegisterAccount()).isNotNull();
        Assertions.assertThat(response.getData().getRegisterAccount().getId()).isNotBlank();
        Assertions.assertThat(response.getData().getRegisterAccount().getLogin()).isEqualTo(input.getLogin());

        return response;
    }

    public GraphQlResponse<RegisterAccountResponseData> registerAccountAllowingKnownBackendIssue(RegistrationInput input) {
        return authService.registerAccount(input);
    }

    @Deprecated
    public GraphQlResponse<RegisterAccountResponseData> registerAccountIgnoringGraphQlErrors(RegistrationInput input) {
        return registerAccountAllowingKnownBackendIssue(input);
    }

    public GraphQlResponse<ActivateAccountResponseData> activateAccount(String activationToken) {
        return authService.activateAccount(activationToken);
    }

    public GraphQlResponse<ActivateAccountResponseData> activateAccountSuccessfully(String activationToken, String expectedLogin) {
        GraphQlResponse<ActivateAccountResponseData> response = authService.activateAccount(activationToken);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount()).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getActivateAccount().getResource().getLogin()).isEqualTo(expectedLogin);

        return response;
    }

    public GraphQlResponse<LoginAccountResponseData> loginAccount(LoginCredentialsInput input) {
        return authService.loginAccount(input);
    }

    public GraphQlResponse<LoginAccountResponseData> loginAccountSuccessfully(LoginCredentialsInput input) {
        GraphQlResponse<LoginAccountResponseData> response = authService.loginAccount(input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getLoginAccount()).isNotNull();
        Assertions.assertThat(response.getData().getLoginAccount().getToken()).isNotBlank();
        Assertions.assertThat(response.getData().getLoginAccount().getUser()).isNotNull();
        Assertions.assertThat(response.getData().getLoginAccount().getUser().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getLoginAccount().getUser().getResource().getLogin())
                .isEqualTo(input.getLogin());

        return response;
    }

    public GraphQlResponse<LogoutAccountResponseData> logoutAccount(String accessToken) {
        return authService.logoutAccount(accessToken);
    }

    public GraphQlResponse<LogoutAccountResponseData> logoutAccountSuccessfully(String accessToken) {
        GraphQlResponse<LogoutAccountResponseData> response = authService.logoutAccount(accessToken);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getLogoutAccount()).isEqualTo("OK");

        return response;
    }

    public GraphQlResponse<ResetPasswordResponseData> resetPassword(ResetPasswordInput input) {
        return authService.resetPassword(input);
    }

    public GraphQlResponse<ResetPasswordResponseData> resetPasswordSuccessfully(ResetPasswordInput input) {
        GraphQlResponse<ResetPasswordResponseData> response = authService.resetPassword(input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource().getLogin())
                .isEqualTo(input.getLogin());

        return response;
    }

    public GraphQlResponse<ChangePasswordResponseData> changePassword(ChangePasswordInput input) {
        return authService.changePassword(input);
    }

    public GraphQlResponse<ChangePasswordResponseData> changePasswordSuccessfully(ChangePasswordInput input) {
        GraphQlResponse<ChangePasswordResponseData> response = authService.changePassword(input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword().getResource().getLogin())
                .isEqualTo(input.getLogin());

        return response;
    }
}