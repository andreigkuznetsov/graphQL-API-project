package com.ak.graphql.dto.mail;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ActivationMailBody {

    @JsonProperty("Login")
    private String login;

    @JsonProperty("ConfirmationLinkUrl")
    private String confirmationLinkUrl;
}