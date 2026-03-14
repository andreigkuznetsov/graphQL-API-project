package com.ak.graphql.api.subscription;

public final class UserSubscriptions {

    private UserSubscriptions() {}

    public static String userLogin() {
        return """
                subscription UserLogin {
                  userLogin {
                    login
                    timestamp
                  }
                }
                """;
    }
}