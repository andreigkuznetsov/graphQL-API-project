package com.ak.graphql.dto.query;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PagingQueryInput {
    private Integer skip;
    private Integer number;
    private Integer size;
}