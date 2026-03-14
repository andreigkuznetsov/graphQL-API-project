package com.ak.graphql.service;

import com.ak.graphql.client.MailClient;
import com.ak.graphql.dto.mail.ActivationMailBody;
import com.ak.graphql.dto.mail.MailMessagesResponse;
import com.ak.graphql.util.JsonUtils;

import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MailService {

    private static final Pattern ACTIVATION_URL_PATTERN =
            Pattern.compile("/activate/([A-Fa-f0-9\\-]{36})");

    private final MailClient mailClient;

    public MailService() {
        this.mailClient = new MailClient();
    }

    public String findActivationTokenByLogin(String login) {
        List<MailMessagesResponse.MailItem> messages = getMessages();

        return messages.stream()
                .map(this::extractBody)
                .filter(body -> containsLogin(body, login))
                .map(this::extractActivationTokenFromBody)
                .filter(token -> token != null && !token.isBlank())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Activation token not found for login: " + login));
    }

    public String findResetPasswordTokenByLogin(String login) {
        List<MailMessagesResponse.MailItem> messages = getMessages();

        return messages.stream()
                .map(this::extractBody)
                .filter(body -> containsLogin(body, login))
                .map(this::extractResetPasswordTokenFromBody)
                .filter(token -> token != null && !token.isBlank())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Reset password token not found for login: " + login));
    }

    private List<MailMessagesResponse.MailItem> getMessages() {
        MailMessagesResponse response = mailClient.getMessages();

        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            throw new IllegalStateException("Mail service returned no messages");
        }

        return response.getItems().stream()
                .filter(item -> item != null && item.getContent() != null && item.getContent().getBody() != null)
                .toList();
    }

    private String extractBody(MailMessagesResponse.MailItem item) {
        return item.getContent().getBody();
    }

    private boolean containsLogin(String body, String login) {
        if (body == null || body.isBlank()) {
            return false;
        }

        return body.contains("\"Login\":\"" + login + "\"")
                || body.contains("\"Login\": \"" + login + "\"")
                || body.contains(login);
    }

    public String extractActivationTokenFromBody(String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalStateException("Mail body is blank");
        }

        try {
            ActivationMailBody mailBody = JsonUtils.fromJson(body, ActivationMailBody.class);
            if (mailBody != null
                    && mailBody.getConfirmationLinkUrl() != null
                    && !mailBody.getConfirmationLinkUrl().isBlank()) {
                return tryExtractTokenFromActivationUrl(mailBody.getConfirmationLinkUrl())
                        .orElseThrow(() -> new IllegalStateException("Activation token not found in ConfirmationLinkUrl"));
            }
        } catch (Exception ignored) {
        }

        return tryExtractTokenFromActivationUrl(body)
                .orElseThrow(() -> new IllegalStateException("Activation token not found in mail body"));
    }

    public String extractResetPasswordTokenFromBody(String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalStateException("Mail body is blank");
        }

        return tryExtractTokenFromActivationUrl(body)
                .orElseThrow(() -> new IllegalStateException("Reset password token not found in mail body"));
    }

    private Optional<String> tryExtractTokenFromActivationUrl(String source) {
        Matcher matcher = ACTIVATION_URL_PATTERN.matcher(source);
        if (matcher.find()) {
            return Optional.ofNullable(matcher.group(1));
        }
        return Optional.empty();
    }
}