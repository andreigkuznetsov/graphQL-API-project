package com.ak.graphql.client.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GraphQlResponse<T> {
    private T data;
    private List<GraphQlError> errors;
}