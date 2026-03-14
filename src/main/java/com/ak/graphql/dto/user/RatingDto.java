package com.ak.graphql.dto.user;

import lombok.Data;

@Data
public class RatingDto {
    private Boolean enabled;
    private Integer quality;
    private Integer quantity;
}