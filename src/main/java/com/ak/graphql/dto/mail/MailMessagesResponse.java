package com.ak.graphql.dto.mail;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class MailMessagesResponse {

    private Integer total;
    private Integer count;
    private Integer start;
    private List<MailItem> items;

    @Data
    public static class MailItem {

        @JsonProperty("ID")
        private String id;

        @JsonProperty("Created")
        private String created;

        @JsonProperty("Content")
        private Content content;
    }

    @Data
    public static class Content {

        @JsonProperty("Body")
        private String body;
    }
}