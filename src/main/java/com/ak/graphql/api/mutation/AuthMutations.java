package com.ak.graphql.api.mutation;

public final class AuthMutations {

    private AuthMutations() {}

    public static String registerAccount() {
        return """
                mutation RegisterAccount($registration: RegistrationInput) {
                  registerAccount(registration: $registration) {
                    id
                    login
                  }
                }
                """;
    }

    public static String activateAccount() {
        return """
                mutation ActivateAccount($activationToken: UUID!) {
                  activateAccount(activationToken: $activationToken) {
                    resource {
                      login
                      status
                      name
                      location
                      registration
                    }
                  }
                }
                """;
    }

    public static String loginAccount() {
        return """
                mutation LoginAccount($login: LoginCredentialsInput) {
                  loginAccount(login: $login) {
                    token
                    user {
                      resource {
                        login
                        status
                        name
                        location
                      }
                    }
                  }
                }
                """;
    }

    public static String logoutAccount() {
        return """
                mutation LogoutAccount($accessToken: String) {
                  logoutAccount(accessToken: $accessToken)
                }
                """;
    }

    public static String resetAccountPassword() {
        return """
                mutation ResetAccountPassword($resetPassword: ResetPasswordInput) {
                  resetAccountPassword(resetPassword: $resetPassword) {
                    resource {
                      login
                      status
                    }
                  }
                }
                """;
    }

    public static String changeAccountPassword() {
        return """
                mutation ChangeAccountPassword($changePassword: ChangePasswordInput) {
                  changeAccountPassword(changePassword: $changePassword) {
                    resource {
                      login
                      status
                    }
                  }
                }
                """;
    }
}