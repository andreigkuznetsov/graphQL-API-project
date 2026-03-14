package com.ak.graphql.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResetPasswordInput {
    private String login;
    private String email;
}