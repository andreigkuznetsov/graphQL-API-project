package com.ak.graphql.dto.response;

import com.ak.graphql.dto.user.EnvelopeOfUser;
import lombok.Data;

@Data
public class LoginAccountResponseData {
    private LoginAccountPayload loginAccount;

    @Data
    public static class LoginAccountPayload {
        private String token;
        private EnvelopeOfUser user;
    }
}