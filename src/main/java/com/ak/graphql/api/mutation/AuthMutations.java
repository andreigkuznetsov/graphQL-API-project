package com.ak.graphql.api.mutation;

public final class AuthMutations {

    private AuthMutations() {
    }

    public static final String REGISTER_ACCOUNT = """
            mutation registerAccount($registration: RegistrationInput) {
              registerAccount(registration: $registration) {
                id
                login
              }
            }
            """;

    public static final String ACTIVATE_ACCOUNT = """
            mutation activateAccount($activationToken: UUID!) {
              activateAccount(activationToken: $activationToken) {
                resource {
                  login
                  name
                  roles
                }
              }
            }
            """;

    public static final String LOGIN_ACCOUNT = """
            mutation loginAccount($login: LoginCredentialsInput) {
              loginAccount(login: $login) {
                token
                user {
                  resource {
                    login
                    name
                    roles
                  }
                }
              }
            }
            """;

    public static final String LOGOUT_ACCOUNT = """
            mutation logoutAccount($accessToken: String) {
              logoutAccount(accessToken: $accessToken)
            }
            """;


    public static final String LOGOUT_ALL_ACCOUNT = """
            mutation logoutAllAccount($accessToken: String) {
              logoutAllAccount(accessToken: $accessToken)
            }
            """;

    public static final String RESET_ACCOUNT_PASSWORD = """
            mutation resetAccountPassword($resetPassword: ResetPasswordInput) {
              resetAccountPassword(resetPassword: $resetPassword) {
                resource {
                  login
                  name
                  roles
                }
              }
            }
            """;

    public static final String CHANGE_ACCOUNT_PASSWORD = """
            mutation changeAccountPassword($changePassword: ChangePasswordInput) {
              changeAccountPassword(changePassword: $changePassword) {
                resource {
                  login
                  name
                  roles
                }
              }
            }
            """;

    public static final String UPDATE_ACCOUNT = """
            mutation updateAccount($accessToken: String, $userData: UpdateUserInput) {
              updateAccount(accessToken: $accessToken, userData: $userData) {
                resource {
                  login
                  status
                  name
                  location
                  icq
                  skype
                  registration
                }
              }
            }
            """;

    public static final String CHANGE_ACCOUNT_EMAIL = """
        mutation changeAccountEmail($changeEmail: ChangeEmailInput) {
          changeAccountEmail(changeEmail: $changeEmail) {
            resource {
              login
              name
              roles
            }
          }
        }
        """;
}