package com.ak.graphql.factory;

import com.ak.graphql.dto.auth.ChangePasswordInput;
import com.ak.graphql.dto.auth.LoginCredentialsInput;
import com.ak.graphql.dto.auth.RegistrationInput;
import com.ak.graphql.dto.auth.ResetPasswordInput;
import com.ak.graphql.util.RandomDataUtils;

public final class TestDataFactory {

    private TestDataFactory() {
    }

    public static RegistrationInput validRegistrationInput() {
        String login = "user_" + RandomDataUtils.randomAlphaNumeric(8);
        String email = RandomDataUtils.randomEmail();
        String password = RandomDataUtils.randomPassword();

        return RegistrationInput.builder()
                .login(login)
                .email(email)
                .password(password)
                .build();
    }

    public static RegistrationInput registrationInputWithEmptyLogin() {
        RegistrationInput input = validRegistrationInput();
        input.setLogin("");
        return input;
    }

    public static RegistrationInput registrationInputWithEmptyEmail() {
        RegistrationInput input = validRegistrationInput();
        input.setEmail("");
        return input;
    }

    public static RegistrationInput registrationInputWithInvalidEmail() {
        RegistrationInput input = validRegistrationInput();
        input.setEmail("invalid-email");
        return input;
    }

    public static RegistrationInput registrationInputWithEmptyPassword() {
        RegistrationInput input = validRegistrationInput();
        input.setPassword("");
        return input;
    }

    public static LoginCredentialsInput validLoginInput(String login, String password) {
        return LoginCredentialsInput.builder()
                .login(login)
                .password(password)
                .rememberMe(false)
                .build();
    }

    public static LoginCredentialsInput loginInputWithInvalidPassword(String login) {
        return LoginCredentialsInput.builder()
                .login(login)
                .password("WrongPassword123!")
                .rememberMe(false)
                .build();
    }

    public static LoginCredentialsInput loginInputWithEmptyLogin(String password) {
        return LoginCredentialsInput.builder()
                .login("")
                .password(password)
                .rememberMe(false)
                .build();
    }

    public static ResetPasswordInput validResetPasswordInput(String login, String email) {
        return ResetPasswordInput.builder()
                .login(login)
                .email(email)
                .build();
    }

    public static ResetPasswordInput resetPasswordInputWithInvalidEmail(String login) {
        return ResetPasswordInput.builder()
                .login(login)
                .email("wrong-email")
                .build();
    }

    public static ChangePasswordInput validChangePasswordInput(String login, String token, String oldPassword, String newPassword) {
        return ChangePasswordInput.builder()
                .login(login)
                .token(token)
                .oldPassword(oldPassword)
                .newPassword(newPassword)
                .build();
    }

    public static String newValidPassword() {
        return RandomDataUtils.randomPassword();
    }

    public static String mailboxFromEmail(String email) {
        int atIndex = email.indexOf("@");
        if (atIndex < 0) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        return email.substring(0, atIndex);
    }
}