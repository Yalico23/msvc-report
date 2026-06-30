package com.msvc_report.app.clients.impl;

import com.msvc_customer.app.model.CreditCardReportObject;
import com.msvc_report.app.clients.CreditCardClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class CreditCardClientImpl implements CreditCardClient {

    private final WebClient webClient;

    @Value("${msvc.credit-card.url}")
    private String creditCardServiceUrl;

    private static final String ERROR_MSG_400 = "Error while using credit card service";
    private static final String ERROR_MSG_500 = "Error while calling credit card service";
    private static final Mono<Throwable> ERROR_400 = Mono.error(new IllegalArgumentException(ERROR_MSG_400));
    private static final Mono<Throwable> ERROR_500 = Mono.error(new IllegalArgumentException(ERROR_MSG_500));

    public CreditCardClientImpl(WebClient.Builder webClient) {
        this.webClient = webClient.build();
    }

    @Override
    public Flux<CreditCardReportObject> getReportByCustomerId(String customerId) {
        return webClient.get()
                .uri(creditCardServiceUrl + "/api/v1/credit/card/report/{customerId}", customerId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, err -> ERROR_400)
                .onStatus(HttpStatusCode::is5xxServerError, err -> ERROR_500)
                .bodyToFlux(CreditCardReportObject.class)
                .doOnComplete(() -> log.info("Report retrieved successfully for id: {}", customerId))
                .doOnError(err -> log.error("Failed to read: {}", err.getMessage()));
    }
}
