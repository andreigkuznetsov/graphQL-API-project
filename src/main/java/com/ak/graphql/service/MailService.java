package com.ak.graphql.service;

import com.ak.graphql.client.MailClient;
import com.ak.graphql.dto.mail.MailMessagesResponse;
import com.ak.graphql.dto.mail.ResetPasswordMailBody;
import com.ak.graphql.dto.mail.ActivationMailBody;
import com.ak.graphql.util.JsonUtils;

import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MailService {

    private static final Pattern UUID_IN_PATH_PATTERN =
            Pattern.compile("([0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12})");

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
                .filter(item -> item != null)
                .toList();
    }

    private String extractBody(MailMessagesResponse.MailItem item) {
        if (item == null || item.getContent() == null) {
            return null;
        }
        return item.getContent().getBody();
    }

    private boolean containsLogin(String body, String login) {
        if (body == null || body.isBlank() || login == null || login.isBlank()) {
            return false;
        }

        return body.contains("\"Login\":\"" + login + "\"")
                || body.contains("\"login\":\"" + login + "\"")
                || body.contains("\"Login\": \"" + login + "\"")
                || body.contains("\"login\": \"" + login + "\"")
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
                return extractUuid(mailBody.getConfirmationLinkUrl())
                        .orElseThrow(() -> new IllegalStateException("Activation token not found in ConfirmationLinkUrl"));
            }
        } catch (Exception ignored) {
        }

        return extractUuid(body)
                .orElseThrow(() -> new IllegalStateException("Activation token not found in mail body"));
    }

    public String extractResetPasswordTokenFromBody(String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalStateException("Mail body is blank");
        }

        try {
            ResetPasswordMailBody mailBody = JsonUtils.fromJson(body, ResetPasswordMailBody.class);
            if (mailBody != null
                    && mailBody.getConfirmationLinkUri() != null
                    && !mailBody.getConfirmationLinkUri().isBlank()) {
                return extractUuid(mailBody.getConfirmationLinkUri())
                        .orElseThrow(() -> new IllegalStateException("Reset password token not found in ConfirmationLinkUri"));
            }
        } catch (Exception ignored) {
        }

        return extractUuid(body)
                .orElseThrow(() -> new IllegalStateException("Reset password token not found in mail body"));
    }

    private Optional<String> extractUuid(String source) {
        Matcher matcher = UUID_IN_PATH_PATTERN.matcher(source);
        if (matcher.find()) {
            return Optional.ofNullable(matcher.group(1));
        }
        return Optional.empty();
    }
}