package com.ak.graphql.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateUserInput {
    private String login;
    private String status;
    private Boolean ratingDisabled;
    private String name;
    private String location;
    private String icq;
    private String skype;
    private String info;
    private UserSettingsInput settings;
}
