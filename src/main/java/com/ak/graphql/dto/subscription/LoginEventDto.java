package com.ak.graphql.dto.subscription;

import lombok.Data;

@Data
public class LoginEventDto {
    private String login;
    private String timestamp;
}