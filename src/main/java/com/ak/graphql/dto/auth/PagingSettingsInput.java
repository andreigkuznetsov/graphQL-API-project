package com.ak.graphql.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PagingSettingsInput {
    private Integer postsPerPage;
    private Integer commentsPerPage;
    private Integer topicsPerPage;
    private Integer messagesPerPage;
    private Integer entitiesPerPage;
}
