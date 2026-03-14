package com.ak.graphql.dto.auth;

import lombok.Data;

@Data
public class AccountRegisterPayload {
    private String id;
    private String login;
}