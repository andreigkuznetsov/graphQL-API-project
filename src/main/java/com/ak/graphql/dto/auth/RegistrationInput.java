package com.ak.graphql.dto.auth;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationInput {
    private String login;
    private String email;
    private String password;
}