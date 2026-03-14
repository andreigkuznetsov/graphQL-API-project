package com.ak.graphql.dto.user;

import lombok.Data;

@Data
public class EnvelopeOfUserDetails {
    private UserDetailsDto resource;
}