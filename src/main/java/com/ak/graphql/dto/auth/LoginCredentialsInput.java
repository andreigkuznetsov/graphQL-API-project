package com.ak.graphql.dto.auth;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginCredentialsInput {
    private String login;
    private String password;
    private Boolean rememberMe;
}