package com.ak.graphql.client;

import com.ak.graphql.client.config.MailConfig;
import com.ak.graphql.dto.mail.MailMessagesResponse;
import com.ak.graphql.util.JsonUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MailClient {

    private static final Logger log = LoggerFactory.getLogger(MailClient.class);

    private final MailConfig mailConfig;

    public MailClient() {
        this.mailConfig = new MailConfig();
    }

    public MailMessagesResponse getMessages(int limit) {
        log.info("Mail request: url={}, limit={}", mailConfig.getBaseUrl(), limit);

        Response response = RestAssured
                .given()
                .queryParam("limit", limit)
                .get(mailConfig.getBaseUrl())
                .then()
                .extract()
                .response();

        String responseJson = response.asString();

        log.info("Mail response: statusCode={}", response.statusCode());
        log.debug("Mail response body: {}", responseJson);

        return JsonUtils.fromJson(responseJson, MailMessagesResponse.class);
    }

    public MailMessagesResponse getMessages() {
        return getMessages(mailConfig.getDefaultLimit());
    }
}