package com.ak.graphql.dto.response;

import com.ak.graphql.dto.user.EnvelopeOfUser;
import lombok.Data;

@Data
public class ChangeAccountPasswordResponseData {
    private EnvelopeOfUser changeAccountPassword;
}