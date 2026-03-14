package com.ak.graphql.step;

import com.ak.graphql.service.MailService;
import org.assertj.core.api.Assertions;
import org.awaitility.Awaitility;

import java.time.Duration;

public class MailSteps {

    private final MailService mailService;

    public MailSteps() {
        this.mailService = new MailService();
    }

    public String getActivationTokenSuccessfully(String mailbox) {
        String token = mailService.getActivationTokenByMailbox(mailbox, 20);
        Assertions.assertThat(token).isNotBlank();
        return token;
    }

    public String waitForActivationToken(String login, String mailbox) {
        return waitForActivationToken(login, mailbox, 20, Duration.ofSeconds(40));
    }

    public String waitForActivationToken(String login, String mailbox, int limit, Duration timeout) {
        final String[] tokenHolder = new String[1];

        Awaitility.await()
                .atMost(timeout)
                .pollInterval(Duration.ofSeconds(2))
                .ignoreExceptions()
                .until(() -> {
                    tokenHolder[0] = mailService.getActivationTokenByLoginOrMailbox(login, mailbox, limit);
                    return tokenHolder[0] != null && !tokenHolder[0].isBlank();
                });

        Assertions.assertThat(tokenHolder[0]).isNotBlank();
        return tokenHolder[0];
    }
}