package com.ak.graphql.dto.response;

import lombok.Data;

@Data
public class RegisterAccountResponseData {
    private RegisterAccountPayload registerAccount;

    @Data
    public static class RegisterAccountPayload {
        private String id;
        private String login;
    }
}