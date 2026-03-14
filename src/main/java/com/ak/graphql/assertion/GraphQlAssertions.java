package com.ak.graphql.assertion;

import com.ak.graphql.client.model.GraphQlError;
import com.ak.graphql.client.model.GraphQlResponse;
import org.assertj.core.api.Assertions;

import java.util.List;

public final class GraphQlAssertions {

    private GraphQlAssertions() {
    }

    public static void assertNoGraphQlErrors(GraphQlResponse<?> response) {
        Assertions.assertThat(response)
                .as("GraphQL response must not be null")
                .isNotNull();

        Assertions.assertThat(response.getErrors())
                .as("GraphQL response must not contain errors")
                .isNullOrEmpty();
    }

    public static void assertHasErrors(GraphQlResponse<?> response) {
        Assertions.assertThat(response)
                .as("GraphQL response must not be null")
                .isNotNull();

        Assertions.assertThat(response.getErrors())
                .as("GraphQL response must contain errors")
                .isNotNull()
                .isNotEmpty();
    }

    public static void assertErrorMessageContains(GraphQlResponse<?> response, String expectedText) {
        assertHasErrors(response);

        List<GraphQlError> errors = response.getErrors();

        Assertions.assertThat(errors)
                .extracting(GraphQlError::getMessage)
                .anySatisfy(message -> Assertions.assertThat(message).containsIgnoringCase(expectedText));
    }

    public static void assertDataPresent(GraphQlResponse<?> response) {
        Assertions.assertThat(response)
                .as("GraphQL response must not be null")
                .isNotNull();

        Assertions.assertThat(response.getData())
                .as("GraphQL response data must not be null")
                .isNotNull();
    }
}