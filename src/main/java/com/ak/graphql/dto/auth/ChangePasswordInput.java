package com.ak.graphql.dto.auth;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangePasswordInput {
    private String login;
    private String token;
    private String oldPassword;
    private String newPassword;
}