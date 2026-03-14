package com.ak.graphql.dto.response;

import com.ak.graphql.dto.user.UserDto;
import lombok.Data;

import java.util.List;

@Data
public class AccountsResponseData {

    private AccountsPayload accounts;

    @Data
    public static class AccountsPayload {
        private List<UserDto> users;
        private PagingDto paging;
    }

    @Data
    public static class PagingDto {
        private Integer totalPagesCount;
        private Integer totalEntitiesCount;
        private Integer currentPage;
        private Integer pageSize;
        private Integer entityNumber;
    }
}