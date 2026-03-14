package com.ak.graphql.service;

import com.ak.graphql.api.mutation.AuthMutations;
import com.ak.graphql.client.GraphQlHttpClient;
import com.ak.graphql.client.model.GraphQlRequest;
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
import com.ak.graphql.util.JsonUtils;
import com.ak.graphql.util.TokenStorage;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.Map;

public class AuthService {

    private final GraphQlHttpClient graphQlHttpClient;

    public AuthService() {
        this.graphQlHttpClient = new GraphQlHttpClient();
    }

    public GraphQlResponse<RegisterAccountResponseData> registerAccount(RegistrationInput registrationInput) {
        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("RegisterAccount")
                        .query(AuthMutations.registerAccount())
                        .variables(Map.of("registration", registrationInput))
                        .build()
        );

        return mapResponse(response, new TypeReference<>() {});
    }

    public GraphQlResponse<ActivateAccountResponseData> activateAccount(String activationToken) {
        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("ActivateAccount")
                        .query(AuthMutations.activateAccount())
                        .variables(Map.of("activationToken", activationToken))
                        .build()
        );

        return mapResponse(response, new TypeReference<>() {});
    }

    public GraphQlResponse<LoginAccountResponseData> loginAccount(LoginCredentialsInput loginCredentialsInput) {
        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("LoginAccount")
                        .query(AuthMutations.loginAccount())
                        .variables(Map.of("login", loginCredentialsInput))
                        .build()
        );

        GraphQlResponse<LoginAccountResponseData> mapped = mapResponse(response, new TypeReference<>() {});

        if (mapped.getData() != null
                && mapped.getData().getLoginAccount() != null
                && mapped.getData().getLoginAccount().getToken() != null) {
            TokenStorage.setAccessToken(mapped.getData().getLoginAccount().getToken());
        }

        return mapped;
    }

    public GraphQlResponse<String> logoutAccount(String accessToken) {
        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("LogoutAccount")
                        .query(AuthMutations.logoutAccount())
                        .variables(Map.of("accessToken", accessToken))
                        .build()
        );

        GraphQlResponse<String> mapped = new GraphQlResponse<>();
        mapped.setErrors(response.getErrors());

        if (response.getData() != null) {
            Object value = response.getData().get("logoutAccount");
            mapped.setData(value == null ? null : String.valueOf(value));
        }

        return mapped;
    }

    public GraphQlResponse<ResetPasswordResponseData> resetAccountPassword(ResetPasswordInput resetPasswordInput) {
        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("ResetAccountPassword")
                        .query(AuthMutations.resetAccountPassword())
                        .variables(Map.of("resetPassword", resetPasswordInput))
                        .build()
        );

        return mapResponse(response, new TypeReference<>() {});
    }

    public GraphQlResponse<ChangePasswordResponseData> changeAccountPassword(ChangePasswordInput changePasswordInput) {
        GraphQlResponse<Map<String, Object>> response = graphQlHttpClient.execute(
                GraphQlRequest.builder()
                        .operationName("ChangeAccountPassword")
                        .query(AuthMutations.changeAccountPassword())
                        .variables(Map.of("changePassword", changePasswordInput))
                        .build()
        );

        return mapResponse(response, new TypeReference<>() {});
    }

    private <T> GraphQlResponse<T> mapResponse(GraphQlResponse<Map<String, Object>> source, TypeReference<T> dataTypeReference) {
        GraphQlResponse<T> target = new GraphQlResponse<>();
        target.setErrors(source.getErrors());

        if (source.getData() != null) {
            String dataJson = JsonUtils.toJson(source.getData());
            T mappedData = JsonUtils.fromJson(dataJson, dataTypeReference);
            target.setData(mappedData);
        }

        return target;
    }
}