package com.ak.graphql.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserSettingsInput {
    private String id;
    private String nannyGreetingsMessage;
    private String colorSchema;
    private PagingSettingsInput paging;
}
