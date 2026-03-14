package com.ak.graphql.dto.response;

import com.ak.graphql.dto.auth.AccountLoginPayload;
import lombok.Data;

@Data
public class LoginAccountResponseData {
    private AccountLoginPayload loginAccount;
}