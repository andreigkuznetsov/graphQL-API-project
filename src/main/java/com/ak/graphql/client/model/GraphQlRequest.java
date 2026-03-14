package com.ak.graphql.client.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GraphQlRequest {
    private String operationName;
    private String query;
    private Map<String, Object> variables;
}