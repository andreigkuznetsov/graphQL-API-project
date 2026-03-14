package com.ak.graphql.api.query;

public final class AccountQueries {

    private AccountQueries() {}

    public static final String ACCOUNT_CURRENT = """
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

    public static final String ACCOUNTS = """
            query Accounts($paging: PagingQueryInput, $withInactive: Boolean!) {
              accounts(withInactive: $withInactive, paging: $paging) {
                users {
                  login
                  roles
                  mediumPictureUrl
                  smallPictureUrl
                  status
                  online
                  name
                  location
                  registration
                  rating {
                    enabled
                    quality
                    quantity
                  }
                }
                paging {
                  totalPagesCount
                  totalEntitiesCount
                  currentPage
                  pageSize
                  entityNumber
                }
              }
            }
            """;
}