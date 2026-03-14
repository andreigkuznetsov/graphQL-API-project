package com.ak.graphql.dto.response;

import com.ak.graphql.dto.user.EnvelopeOfUserDetails;
import lombok.Data;

@Data
public class UpdateAccountResponseData {
    private EnvelopeOfUserDetails updateAccount;
}
