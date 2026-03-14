package com.ak.graphql.dto.user;

import lombok.Data;

import java.util.List;

@Data
public class UserDetailsDto {
    private String icq;
    private String skype;
    private String originalPictureUrl;
    private String login;
    private List<String> roles;
    private String mediumPictureUrl;
    private String smallPictureUrl;
    private String status;
    private String online;
    private String name;
    private String location;
    private String registration;
}