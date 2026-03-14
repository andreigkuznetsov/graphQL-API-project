package com.ak.graphql.tests.account;

import com.ak.graphql.dto.query.PagingQueryInput;
import com.ak.graphql.base.BaseApiTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class AccountsPositiveTest extends BaseApiTest {

    @Test
    void shouldReturnAccountsListWithPaging() {
        PagingQueryInput paging = PagingQueryInput.builder()
                .skip(1)
                .number(1)
                .size(1)
                .build();

        var response = accountSteps.accountsSuccessfully(paging, true);

        Assertions.assertThat(response.getData().getAccounts().getUsers()).isNotEmpty();

        var firstUser = response.getData().getAccounts().getUsers().getFirst();

        Assertions.assertThat(firstUser.getLogin()).isNotBlank();
        Assertions.assertThat(firstUser.getRoles()).isNotNull();
        Assertions.assertThat(firstUser.getRating()).isNotNull();
        Assertions.assertThat(firstUser.getRating().getEnabled()).isNotNull();
        Assertions.assertThat(response.getData().getAccounts().getPaging().getCurrentPage()).isEqualTo(1);
        Assertions.assertThat(response.getData().getAccounts().getPaging().getPageSize()).isEqualTo(1);
        Assertions.assertThat(response.getData().getAccounts().getPaging().getTotalEntitiesCount())
                .isGreaterThan(0);
    }
}