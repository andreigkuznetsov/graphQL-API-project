package com.ak.graphql.dto.mail;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ResetPasswordMailBody {

    @JsonProperty("Login")
    private String login;

    @JsonProperty("ConfirmationLinkUri")
    private String confirmationLinkUri;
}