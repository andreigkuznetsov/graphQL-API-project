package com.ak.graphql.tests.account;

import com.ak.graphql.dto.query.PagingQueryInput;
import com.ak.graphql.base.BaseApiTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("integration")
class AccountsNegativeTest extends BaseApiTest {

    @Test
    void shouldFallbackToDefaultPagingWhenSizeIsNegative() {
        PagingQueryInput paging = PagingQueryInput.builder()
                .skip(0)
                .number(1)
                .size(-1)
                .build();

        var response = accountSteps.accounts(paging, true);

        Assertions.assertThat(response).isNotNull();
        Assertions.assertThat(response.getErrors()).isNullOrEmpty();
        Assertions.assertThat(response.getData()).isNotNull();
        Assertions.assertThat(response.getData().getAccounts()).isNotNull();
        Assertions.assertThat(response.getData().getAccounts().getPaging()).isNotNull();

        Assertions.assertThat(response.getData().getAccounts().getPaging().getCurrentPage())
                .isEqualTo(1);

        Assertions.assertThat(response.getData().getAccounts().getPaging().getPageSize())
                .isEqualTo(10);

        Assertions.assertThat(response.getData().getAccounts().getUsers())
                .isNotNull();
    }
}