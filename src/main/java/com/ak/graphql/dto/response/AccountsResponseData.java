package com.ak.graphql.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class AccountsResponseData {

    private AccountsPayload accounts;

    @Data
    public static class AccountsPayload {
        private List<AccountUser> users;
        private Paging paging;
    }

    @Data
    public static class AccountUser {
        private String login;
        private String status;
        private String name;
    }

    @Data
    public static class Paging {
        private Integer currentPage;
        private Integer totalPagesCount;
        private Integer totalEntitiesCount;
    }
}