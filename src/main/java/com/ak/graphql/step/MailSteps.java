package com.ak.graphql.step;

import com.ak.graphql.service.MailService;
import org.assertj.core.api.Assertions;

import java.time.Duration;

import static org.awaitility.Awaitility.await;

public class MailSteps {

    private final MailService mailService;

    public MailSteps() {
        this.mailService = new MailService();
    }

    public String waitForActivationToken(String login) {
        return waitForActivationToken(login, Duration.ofSeconds(30), Duration.ofSeconds(2));
    }

    public String waitForActivationToken(String login, Duration timeout, Duration pollInterval) {
        final String[] tokenHolder = new String[1];

        await()
                .atMost(timeout)
                .pollInterval(pollInterval)
                .ignoreExceptions()
                .untilAsserted(() -> {
                    String token = mailService.findActivationTokenByLogin(login);
                    Assertions.assertThat(token).isNotBlank();
                    tokenHolder[0] = token;
                });

        return tokenHolder[0];
    }

    public String waitForResetPasswordToken(String login) {
        return waitForResetPasswordToken(login, Duration.ofSeconds(30), Duration.ofSeconds(2));
    }

    public String waitForResetPasswordToken(String login, Duration timeout, Duration pollInterval) {
        final String[] tokenHolder = new String[1];

        await()
                .atMost(timeout)
                .pollInterval(pollInterval)
                .ignoreExceptions()
                .untilAsserted(() -> {
                    String token = mailService.findResetPasswordTokenByLogin(login);
                    Assertions.assertThat(token).isNotBlank();
                    tokenHolder[0] = token;
                });

        return tokenHolder[0];
    }
}