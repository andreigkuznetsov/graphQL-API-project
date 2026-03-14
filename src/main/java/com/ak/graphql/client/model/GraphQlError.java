package com.ak.graphql.client.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GraphQlError {
    private String message;
    private List<Object> path;
    private List<Map<String, Object>> locations;
    private Map<String, Object> extensions;
}