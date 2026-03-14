package com.ak.graphql.factory;

import com.ak.graphql.dto.auth.ChangePasswordInput;
import com.ak.graphql.dto.auth.LoginCredentialsInput;
import com.ak.graphql.dto.auth.RegistrationInput;
import com.ak.graphql.dto.auth.ResetPasswordInput;
import com.ak.graphql.dto.auth.UpdateUserInput;
import com.ak.graphql.util.RandomDataUtils;
import com.ak.graphql.dto.auth.ChangeEmailInput;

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

    public static ResetPasswordInput resetPasswordInput(String login, String email) {
        return ResetPasswordInput.builder()
                .login(login)
                .email(email)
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

    public static ChangePasswordInput changePasswordInput(
            String login,
            String token,
            String oldPassword,
            String newPassword
    ) {
        return ChangePasswordInput.builder()
                .login(login)
                .token(token)
                .oldPassword(oldPassword)
                .newPassword(newPassword)
                .build();
    }

    public static String newPassword() {
        return "NewPassword123!";
    }

    public static String invalidToken() {
        return "00000000-0000-0000-0000-000000000000";
    }

    public static ChangeEmailInput validChangeEmailInput(RegistrationInput registration, String newEmail) {
        return ChangeEmailInput.builder()
                .login(registration.getLogin())
                .password(registration.getPassword())
                .email(newEmail)
                .build();
    }

    public static ChangeEmailInput changeEmailInput(String login, String password, String email) {
        return ChangeEmailInput.builder()
                .login(login)
                .password(password)
                .email(email)
                .build();
    }

    public static UpdateUserInput validUpdateUserInput(RegistrationInput registration) {
        String suffix = RandomDataUtils.randomAlphaNumeric(4);

        return UpdateUserInput.builder()
                .login(registration.getLogin())
                .status("status-" + suffix)
                .name("Name " + suffix)
                .location("Location " + suffix)
                .icq("12345" + suffix)
                .skype("skype-" + suffix)
                .info("info-" + suffix)
                .build();
    }
}
