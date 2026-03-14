package com.ak.graphql.service;

import com.ak.graphql.client.MailClient;
import com.ak.graphql.dto.mail.ActivationMailBody;
import com.ak.graphql.dto.mail.MailMessagesResponse;
import com.ak.graphql.util.JsonUtils;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MailService {

    private static final Pattern ACTIVATION_TOKEN_PATTERN = Pattern.compile("activate/([a-fA-F0-9\\-]+)");

    private final MailClient mailClient;

    public MailService() {
        this.mailClient = new MailClient();
    }

    public String getActivationTokenByMailbox(String mailbox, int limit) {
        MailMessagesResponse response = mailClient.getMessages(limit);

        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            throw new IllegalStateException("No mail messages returned from mail service");
        }

        List<MailMessagesResponse.MailItem> matchedItems = response.getItems().stream()
                .filter(item -> item.getTo() != null)
                .filter(item -> item.getTo().stream()
                        .anyMatch(address -> mailbox.equals(address.getMailbox())))
                .sorted(Comparator.comparing(MailMessagesResponse.MailItem::getCreated).reversed())
                .toList();

        if (matchedItems.isEmpty()) {
            throw new IllegalStateException("No email found for mailbox: " + mailbox);
        }

        for (MailMessagesResponse.MailItem item : matchedItems) {
            String body = Optional.ofNullable(item.getContent())
                    .map(MailMessagesResponse.MailContent::getBody)
                    .orElse(null);

            if (body == null || body.isBlank()) {
                continue;
            }

            String token = extractActivationTokenFromBody(body);
            if (token != null && !token.isBlank()) {
                return token;
            }
        }

        throw new IllegalStateException("Activation token not found for mailbox: " + mailbox);
    }

    public String getActivationTokenByLoginOrMailbox(String login, String mailbox, int limit) {
        MailMessagesResponse response = mailClient.getMessages(limit);

        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            throw new IllegalStateException("No mail messages returned from mail service");
        }

        List<MailMessagesResponse.MailItem> matchedItems = response.getItems().stream()
                .filter(item -> {
                    String body = Optional.ofNullable(item.getContent())
                            .map(MailMessagesResponse.MailContent::getBody)
                            .orElse("");

                    boolean mailboxMatched = item.getTo() != null && item.getTo().stream()
                            .anyMatch(address -> mailbox.equals(address.getMailbox()));

                    boolean loginMatched = body.contains("\"Login\":\"" + login + "\"")
                            || body.contains("\"login\":\"" + login + "\"")
                            || body.contains(login);

                    return mailboxMatched || loginMatched;
                })
                .sorted(Comparator.comparing(MailMessagesResponse.MailItem::getCreated).reversed())
                .toList();

        if (matchedItems.isEmpty()) {
            throw new IllegalStateException(
                    "No email found for login/mailbox. login=" + login + ", mailbox=" + mailbox
            );
        }

        for (MailMessagesResponse.MailItem item : matchedItems) {
            String body = Optional.ofNullable(item.getContent())
                    .map(MailMessagesResponse.MailContent::getBody)
                    .orElse(null);

            if (body == null || body.isBlank()) {
                continue;
            }

            String token = extractActivationTokenFromBody(body);
            if (token != null && !token.isBlank()) {
                return token;
            }
        }

        throw new IllegalStateException(
                "Activation token not found for login/mailbox. login=" + login + ", mailbox=" + mailbox
        );
    }

    public String extractActivationTokenFromBody(String body) {
        try {
            ActivationMailBody mailBody = JsonUtils.fromJson(body, ActivationMailBody.class);
            if (mailBody.getConfirmationLinkUrl() != null) {
                return extractTokenFromUrl(mailBody.getConfirmationLinkUrl());
            }
        } catch (Exception ignored) {
            // fallback to regex parsing from raw body
        }

        return extractTokenFromUrl(body);
    }

    public String extractTokenFromUrl(String source) {
        Matcher matcher = ACTIVATION_TOKEN_PATTERN.matcher(source);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalStateException("Activation token not found in source: " + source);
    }
}