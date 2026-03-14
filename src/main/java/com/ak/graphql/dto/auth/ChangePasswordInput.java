package com.ak.graphql.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ChangePasswordInput {
    private String login;
    private String token;
    private String oldPassword;
    private String newPassword;
}