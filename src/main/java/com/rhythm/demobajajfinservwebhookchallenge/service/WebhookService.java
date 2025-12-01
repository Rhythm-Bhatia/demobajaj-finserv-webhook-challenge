package com.rhythm.demobajajfinservwebhookchallenge.service;

import com.rhythm.demobajajfinservwebhookchallenge.dto.SolutionRequest;
import com.rhythm.demobajajfinservwebhookchallenge.dto.WebhookRequest;
import com.rhythm.demobajajfinservwebhookchallenge.dto.WebhookResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class WebhookService {

    private final WebClient webClient;

    public WebhookResponse generateWebhook(WebhookRequest request) {
        return webClient.post()
                .uri("/hiring/generateWebhook/JAVA")
                .header("Content-Type", "application/json")
                .body(Mono.just(request), WebhookRequest.class)
                .retrieve()
                .bodyToMono(WebhookResponse.class)
                .block();
    }

    public String submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        SolutionRequest solution = SolutionRequest.builder()
                .finalQuery(sqlQuery)
                .build();

        return webClient.post()
                .uri(webhookUrl)
                .header("Authorization", accessToken)
                .header("Content-Type", "application/json")
                .body(Mono.just(solution), SolutionRequest.class)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
