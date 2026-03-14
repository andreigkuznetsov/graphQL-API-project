package com.ak.graphql.step;

import com.ak.graphql.assertion.GraphQlAssertions;
import com.ak.graphql.client.model.GraphQlResponse;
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
        return accountService.accountCurrent(accessToken);
    }

    public AccountCurrentResponseData accountCurrentSuccessfully(String accessToken, String expectedLogin) {
        GraphQlResponse<AccountCurrentResponseData> response = accountService.accountCurrent(accessToken);

        GraphQlAssertions.assertNoErrors(response);
        GraphQlAssertions.assertDataPresent(response);

        Assertions.assertThat(response.getData().getAccountCurrent()).isNotNull();
        Assertions.assertThat(response.getData().getAccountCurrent().getResource()).isNotNull();
        Assertions.assertThat(response.getData().getAccountCurrent().getResource().getLogin()).isEqualTo(expectedLogin);

        return response.getData();
    }

    public GraphQlResponse<AccountsResponseData> accounts(Integer skip, Integer number, Integer size, boolean withInactive) {
        return accountService.accounts(skip, number, size, withInactive);
    }

    public AccountsResponseData accountsSuccessfully(Integer skip, Integer number, Integer size, boolean withInactive) {
        GraphQlResponse<AccountsResponseData> response = accountService.accounts(skip, number, size, withInactive);

        GraphQlAssertions.assertNoErrors(response);
        GraphQlAssertions.assertDataPresent(response);

        Assertions.assertThat(response.getData().getAccounts()).isNotNull();
        Assertions.assertThat(response.getData().getAccounts().getUsers()).isNotNull();

        return response.getData();
    }
}