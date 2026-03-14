package com.ak.graphql.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ChangeEmailInput {
    private String login;
    private String password;
    private String email;
}