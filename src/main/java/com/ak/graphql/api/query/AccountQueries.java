package com.ak.graphql.api.query;

public final class AccountQueries {

    private AccountQueries() {}

    public static String accountCurrent() {
        return """
                query AccountCurrent($accessToken: String) {
                  accountCurrent(accessToken: $accessToken) {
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
    }

    public static String accounts() {
        return """
                query Accounts($paging: PagingQueryInput, $withInactive: Boolean!) {
                  accounts(paging: $paging, withInactive: $withInactive) {
                    users {
                      login
                      status
                      name
                    }
                    paging {
                      currentPage
                      totalPagesCount
                      totalEntitiesCount
                    }
                  }
                }
                """;
    }
}