package com.ak.graphql.dto.response;

import com.ak.graphql.dto.auth.AccountRegisterPayload;
import lombok.Data;

@Data
public class RegisterAccountResponseData {
    private AccountRegisterPayload registerAccount;
}