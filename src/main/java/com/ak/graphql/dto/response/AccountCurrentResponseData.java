package com.ak.graphql.dto.response;

import com.ak.graphql.dto.user.EnvelopeOfUserDetails;
import lombok.Data;

@Data
public class AccountCurrentResponseData {
    private EnvelopeOfUserDetails accountCurrent;
}