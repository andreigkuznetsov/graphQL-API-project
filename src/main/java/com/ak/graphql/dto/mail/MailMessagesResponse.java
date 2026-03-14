package com.ak.graphql.dto.mail;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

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

        @JsonProperty("From")
        private MailAddress from;

        @JsonProperty("To")
        private List<MailAddress> to;

        @JsonProperty("Content")
        private MailContent content;

        @JsonProperty("Created")
        private String created;
    }

    @Data
    public static class MailAddress {
        @JsonProperty("Mailbox")
        private String mailbox;

        @JsonProperty("Domain")
        private String domain;
    }

    @Data
    public static class MailContent {
        @JsonProperty("Headers")
        private Map<String, List<String>> headers;

        @JsonProperty("Body")
        private String body;

        @JsonProperty("Size")
        private Integer size;
    }
}