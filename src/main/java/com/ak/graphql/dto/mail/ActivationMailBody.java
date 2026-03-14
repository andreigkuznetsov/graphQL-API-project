package com.ak.graphql.dto.mail;

import lombok.Data;

@Data
public class ActivationMailBody {
    private String login;
    private String confirmationLinkUrl;
}