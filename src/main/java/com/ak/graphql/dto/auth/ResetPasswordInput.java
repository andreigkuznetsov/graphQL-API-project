package com.ak.graphql.dto.auth;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResetPasswordInput {
    private String login;
    private String email;
}