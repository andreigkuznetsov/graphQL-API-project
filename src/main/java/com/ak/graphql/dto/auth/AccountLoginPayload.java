package com.ak.graphql.dto.auth;

import com.ak.graphql.dto.user.EnvelopeOfUser;
import lombok.Data;

@Data
public class AccountLoginPayload {
    private String token;
    private EnvelopeOfUser user;
}