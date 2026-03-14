package com.ak.graphql.dto.user;

import lombok.Data;

import java.util.List;

@Data
public class UserDto {
    private String login;
    private List<String> roles;
    private String mediumPictureUrl;
    private String smallPictureUrl;
    private String status;
    private String online;
    private String name;
    private String location;
    private String registration;
    private RatingDto rating;
}