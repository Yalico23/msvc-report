package com.msvc_report.app.clients.impl;

import com.msvc_customer.app.model.AccountReportObject;
import com.msvc_report.app.clients.AccountClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class AccountClientImpl implements AccountClient {

    private final WebClient webClient;

    @Value("${msvc.account.url}")
    private String accountServiceUrl;

    private static final String ERROR_MSG_400 = "Error while creating reservation";
    private static final String ERROR_MSG_500 = "Error while calling reservation service";
    private static final Mono<Throwable> ERROR_400 = Mono.error(new IllegalArgumentException(ERROR_MSG_400));
    private static final Mono<Throwable> ERROR_500 = Mono.error(new IllegalArgumentException(ERROR_MSG_500));

    public AccountClientImpl(WebClient.Builder webClient) {
        this.webClient = webClient.build();
    }

    @Override
    public Flux<AccountReportObject> getReportAccountByCustomerId(String customerId) {
        return webClient.get()
                .uri(accountServiceUrl + "/api/v1/account/reports/customerid/{customerId}", customerId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, err -> ERROR_400)
                .onStatus(HttpStatusCode::is5xxServerError, err -> ERROR_500)
                .bodyToFlux(AccountReportObject.class)
                .doOnComplete(() -> log.info("Report retrieved successfully for id: {}", customerId))
                .doOnError(err -> log.error("Failed to read: {}", err.getMessage()));
    }
}
