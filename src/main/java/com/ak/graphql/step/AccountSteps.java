package com.ak.graphql.step;

import com.ak.graphql.assertion.GraphQlAssertions;
import com.ak.graphql.client.model.GraphQlResponse;
import com.ak.graphql.dto.query.PagingQueryInput;
import com.ak.graphql.dto.response.AccountCurrentResponseData;
import com.ak.graphql.dto.response.AccountsResponseData;
import com.ak.graphql.service.AccountService;
import org.assertj.core.api.Assertions;

public class AccountSteps {

    private final AccountService accountService;

    public AccountSteps() {
        this.accountService = new AccountService();
    }

    public GraphQlResponse<AccountCurrentResponseData> accountCurrent(String accessToken) {
        return accountService.getCurrentAccount(accessToken);
    }

    public GraphQlResponse<AccountCurrentResponseData> accountCurrentSuccessfully(
            String accessToken,
            String expectedLogin
    ) {
        GraphQlResponse<AccountCurrentResponseData> response =
                accountService.getCurrentAccount(accessToken);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getAccountCurrent()).isNotNull();
        Assertions.assertThat(response.getData().getAccountCurrent().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getAccountCurrent().getResource().getLogin())
                .isEqualTo(expectedLogin);

        return response;
    }

    public GraphQlResponse<AccountsResponseData> accounts(PagingQueryInput paging, boolean withInactive) {
        return accountService.getAccounts(paging, withInactive);
    }

    public GraphQlResponse<AccountsResponseData> accountsSuccessfully(
            PagingQueryInput paging,
            boolean withInactive
    ) {
        GraphQlResponse<AccountsResponseData> response =
                accountService.getAccounts(paging, withInactive);

        GraphQlAssertions.assertNoGraphQlErrors(response);
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getAccounts()).isNotNull();
        Assertions.assertThat(response.getData().getAccounts().getUsers()).isNotNull();
        Assertions.assertThat(response.getData().getAccounts().getUsers()).isNotEmpty();
        Assertions.assertThat(response.getData().getAccounts().getPaging()).isNotNull();

        return response;
    }
}