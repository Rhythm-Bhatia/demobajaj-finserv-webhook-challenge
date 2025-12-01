package com.rhythm.demobajajfinservwebhookchallenge.runner;

import com.rhythm.demobajajfinservwebhookchallenge.dto.WebhookRequest;
import com.rhythm.demobajajfinservwebhookchallenge.dto.WebhookResponse;
import com.rhythm.demobajajfinservwebhookchallenge.service.SqlQueryBuilder;
import com.rhythm.demobajajfinservwebhookchallenge.service.WebhookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class WebhookRunner implements CommandLineRunner {

    private final WebhookService webhookService;
    private final SqlQueryBuilder sqlQueryBuilder;

    @Override
    public void run(String... args) {
        log.info("Starting Bajaj Finserv Webhook Challenge...");

        WebhookRequest request = WebhookRequest.builder()
                .name("Rhythm Bhatia")
                .regNo("22BLC1198")
                .email("rhythmbhatia19@gmail.com")
                .build();

        WebhookResponse response = webhookService.generateWebhook(request);

        if (response == null) {
            log.error("Failed to generate webhook");
            return;
        }

        log.info("Webhook URL: {}", response.getWebhook());
        log.info("Access Token received");

        String sqlQuery = sqlQueryBuilder.buildSqlQuery();
        log.info("SQL Query generated:\n{}", sqlQuery);

        String result = webhookService.submitSolution(response.getWebhook(), response.getAccessToken(), sqlQuery);
        log.info("Solution submitted. Response: {}", result);

        log.info("Challenge completed successfully!");
    }
}
