package com.ak.graphql.service;

import com.ak.graphql.api.mutation.AuthMutations;
import com.ak.graphql.client.model.GraphQlRequest;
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
import com.ak.graphql.service.base.BaseGraphQlService;
import com.ak.graphql.util.TokenStorage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.ak.graphql.dto.auth.ChangeEmailInput;
import com.ak.graphql.dto.response.ChangeAccountEmailResponseData;
import com.ak.graphql.dto.response.ResetAccountPasswordResponseData;
import com.ak.graphql.dto.response.ChangeAccountPasswordResponseData;
import com.ak.graphql.dto.response.LogoutAllAccountResponseData;

import java.util.Map;

public class AuthService extends BaseGraphQlService {

    public GraphQlResponse<RegisterAccountResponseData> registerAccount(RegistrationInput input) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("registerAccount")
                .query(AuthMutations.REGISTER_ACCOUNT)
                .variables(Map.of("registration", input))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<RegisterAccountResponseData>>() {}
        );
    }

    public GraphQlResponse<ActivateAccountResponseData> activateAccount(String activationToken) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("activateAccount")
                .query(AuthMutations.ACTIVATE_ACCOUNT)
                .variables(Map.of("activationToken", activationToken))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<ActivateAccountResponseData>>() {}
        );
    }

    public GraphQlResponse<LoginAccountResponseData> loginAccount(LoginCredentialsInput input) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("loginAccount")
                .query(AuthMutations.LOGIN_ACCOUNT)
                .variables(Map.of("login", input))
                .build();

        GraphQlResponse<LoginAccountResponseData> response = graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<LoginAccountResponseData>>() {}
        );

        if (response.getData() != null
                && response.getData().getLoginAccount() != null
                && response.getData().getLoginAccount().getToken() != null
                && !response.getData().getLoginAccount().getToken().isBlank()) {
            TokenStorage.setAccessToken(response.getData().getLoginAccount().getToken());
        }

        return response;
    }

    public GraphQlResponse<LogoutAccountResponseData> logoutAccount(String accessToken) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("logoutAccount")
                .query(AuthMutations.LOGOUT_ACCOUNT)
                .variables(Map.of("accessToken", accessToken))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<LogoutAccountResponseData>>() {}
        );
    }

    public GraphQlResponse<LogoutAllAccountResponseData> logoutAllAccount(String accessToken) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("logoutAllAccount")
                .query(AuthMutations.LOGOUT_ALL_ACCOUNT)
                .variables(Map.of("accessToken", accessToken))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<LogoutAllAccountResponseData>>() {}
        );
    }

    public GraphQlResponse<ResetAccountPasswordResponseData> resetPassword(ResetPasswordInput input) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("resetAccountPassword")
                .query(AuthMutations.RESET_ACCOUNT_PASSWORD)
                .variables(Map.of("resetPassword", input))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<com.ak.graphql.dto.response.ResetAccountPasswordResponseData>>() {}
        );
    }

    public GraphQlResponse<ChangeAccountPasswordResponseData> changePassword(ChangePasswordInput input) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("changeAccountPassword")
                .query(AuthMutations.CHANGE_ACCOUNT_PASSWORD)
                .variables(Map.of("changePassword", input))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<com.ak.graphql.dto.response.ChangeAccountPasswordResponseData>>() {}
        );
    }

    public GraphQlResponse<UpdateAccountResponseData> updateAccount(String accessToken, UpdateUserInput input) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("updateAccount")
                .query(AuthMutations.UPDATE_ACCOUNT)
                .variables(Map.of(
                        "accessToken", accessToken,
                        "userData", input
                ))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<UpdateAccountResponseData>>() {}
        );
    }

    public GraphQlResponse<ChangeAccountEmailResponseData> changeAccountEmail(ChangeEmailInput input) {
        GraphQlRequest request = GraphQlRequest.builder()
                .operationName("changeAccountEmail")
                .query(AuthMutations.CHANGE_ACCOUNT_EMAIL)
                .variables(Map.of("changeEmail", input))
                .build();

        return graphQlHttpClient.execute(
                request,
                new TypeReference<GraphQlResponse<ChangeAccountEmailResponseData>>() {}
        );
    }
}