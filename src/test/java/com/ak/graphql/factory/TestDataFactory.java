package com.ak.graphql.factory;

import com.ak.graphql.dto.auth.ChangePasswordInput;
import com.ak.graphql.dto.auth.LoginCredentialsInput;
import com.ak.graphql.dto.auth.RegistrationInput;
import com.ak.graphql.dto.auth.ResetPasswordInput;
import com.ak.graphql.util.RandomDataUtils;

public final class TestDataFactory {

    private TestDataFactory() {
    }

    public static RegistrationInput validRegistration() {
        String suffix = RandomDataUtils.randomAlphaNumeric(6);

        return RegistrationInput.builder()
                .login("user" + suffix)
                .email("user" + suffix + "@mail.ru")
                .password("Password123!")
                .build();
    }

    public static RegistrationInput registrationWithLogin(String login) {
        RegistrationInput input = validRegistration();
        input.setLogin(login);
        return input;
    }

    public static RegistrationInput registrationWithEmail(String email) {
        RegistrationInput input = validRegistration();
        input.setEmail(email);
        return input;
    }

    public static RegistrationInput registrationWithPassword(String password) {
        RegistrationInput input = validRegistration();
        input.setPassword(password);
        return input;
    }

    public static LoginCredentialsInput validLoginCredentials(RegistrationInput registration) {
        return LoginCredentialsInput.builder()
                .login(registration.getLogin())
                .password(registration.getPassword())
                .rememberMe(false)
                .build();
    }

    public static LoginCredentialsInput loginCredentials(String login, String password) {
        return LoginCredentialsInput.builder()
                .login(login)
                .password(password)
                .rememberMe(false)
                .build();
    }

    public static ResetPasswordInput validResetPasswordInput(RegistrationInput registration) {
        return ResetPasswordInput.builder()
                .login(registration.getLogin())
                .email(registration.getEmail())
                .build();
    }

    public static ChangePasswordInput validChangePasswordInput(
            RegistrationInput registration,
            String resetToken,
            String newPassword
    ) {
        return ChangePasswordInput.builder()
                .login(registration.getLogin())
                .token(resetToken)
                .oldPassword(registration.getPassword())
                .newPassword(newPassword)
                .build();
    }

    public static String newPassword() {
        return "NewPassword123!";
    }
}