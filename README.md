# Bajaj Finserv Webhook Challenge

Spring Boot application that auto-executes webhook workflow on startup.

## Tech Stack
- Spring Boot 3.5.8
- Java 17
- Gradle (Kotlin DSL)
- WebClient

## Workflow

1. App starts
2. POST to `/hiring/generateWebhook/JAVA`
3. Receive webhook URL + JWT token
4. Build SQL query
5. Submit solution with JWT auth

## Project Structure

```
src/main/java/com/rhythm/demobajajfinservwebhookchallenge/
├── DemobajajFinservWebhookChallengeApplication.java
├── config/
│   └── RestClientConfig.java
├── dto/
│   ├── WebhookRequest.java
│   ├── WebhookResponse.java
│   └── SolutionRequest.java
├── runner/
│   └── WebhookRunner.java
└── service/
    ├── WebhookService.java
    └── SqlQueryBuilder.java
```
