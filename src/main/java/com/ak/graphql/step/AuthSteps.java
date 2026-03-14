package com.ak.graphql.step;

import com.ak.graphql.assertion.GraphQlAssertions;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.auth.ChangePasswordInput;
import com.ak.graphql.dto.auth.LoginCredentialsInput;
import com.ak.graphql.dto.auth.RegistrationInput;
import com.ak.graphql.dto.auth.ResetPasswordInput;
import com.ak.graphql.dto.auth.UpdateUserInput;
import com.ak.graphql.dto.response.ActivateAccountResponseData;
import com.ak.graphql.dto.response.LoginAccountResponseData;
import com.ak.graphql.dto.response.LogoutAccountResponseData;
import com.ak.graphql.dto.response.RegisterAccountResponseData;
import com.ak.graphql.dto.response.UpdateAccountResponseData;
import com.ak.graphql.service.AuthService;
import org.assertj.core.api.Assertions;
import com.ak.graphql.dto.auth.ChangeEmailInput;
import com.ak.graphql.dto.response.ChangeAccountEmailResponseData;
import com.ak.graphql.dto.response.ResetAccountPasswordResponseData;
import com.ak.graphql.dto.response.ChangeAccountPasswordResponseData;
import com.ak.graphql.dto.response.LogoutAllAccountResponseData;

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

    public GraphQlResponse<LogoutAllAccountResponseData> logoutAllAccount(String accessToken) {
        return authService.logoutAllAccount(accessToken);
    }

    public GraphQlResponse<LogoutAllAccountResponseData> logoutAllAccountSuccessfully(String accessToken) {
        GraphQlResponse<LogoutAllAccountResponseData> response = authService.logoutAllAccount(accessToken);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getLogoutAllAccount()).isEqualTo("OK");

        return response;
    }

    public GraphQlResponse<ResetAccountPasswordResponseData> resetPassword(ResetPasswordInput input) {
        return authService.resetPassword(input);
    }

    public GraphQlResponse<ResetAccountPasswordResponseData> resetPasswordSuccessfully(ResetPasswordInput input) {
        GraphQlResponse<com.ak.graphql.dto.response.ResetAccountPasswordResponseData> response = authService.resetPassword(input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getResetAccountPassword().getResource().getLogin())
                .isEqualTo(input.getLogin());

        return response;
    }

    public GraphQlResponse<ChangeAccountPasswordResponseData> changePassword(ChangePasswordInput input) {
        return authService.changePassword(input);
    }

    public GraphQlResponse<ChangeAccountPasswordResponseData> changePasswordSuccessfully(ChangePasswordInput input) {
        GraphQlResponse<com.ak.graphql.dto.response.ChangeAccountPasswordResponseData> response = authService.changePassword(input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountPassword().getResource().getLogin())
                .isEqualTo(input.getLogin());

        return response;
    }

    public GraphQlResponse<UpdateAccountResponseData> updateAccount(String accessToken, UpdateUserInput input) {
        return authService.updateAccount(accessToken, input);
    }

    public GraphQlResponse<UpdateAccountResponseData> updateAccountSuccessfully(String accessToken, UpdateUserInput input) {
        GraphQlResponse<UpdateAccountResponseData> response = authService.updateAccount(accessToken, input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getUpdateAccount()).isNotNull();
        Assertions.assertThat(response.getData().getUpdateAccount().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getUpdateAccount().getResource().getLogin())
                .isEqualTo(input.getLogin());

        return response;
    }

    public GraphQlResponse<ChangeAccountEmailResponseData> changeAccountEmail(ChangeEmailInput input) {
        return authService.changeAccountEmail(input);
    }

    public GraphQlResponse<ChangeAccountEmailResponseData> changeAccountEmailSuccessfully(ChangeEmailInput input) {
        GraphQlResponse<ChangeAccountEmailResponseData> response =
                authService.changeAccountEmail(input);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountEmail()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountEmail().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getChangeAccountEmail().getResource().getLogin())
                .isEqualTo(input.getLogin());

        return response;
    }
}