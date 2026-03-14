package com.ak.graphql.dto.response;

import com.ak.graphql.dto.user.EnvelopeOfUser;
import lombok.Data;

@Data
public class ChangePasswordResponseData {
    private EnvelopeOfUser changeAccountPassword;
}