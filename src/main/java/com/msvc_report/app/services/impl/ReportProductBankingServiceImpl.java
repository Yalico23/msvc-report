package com.msvc_report.app.services.impl;

import com.msvc_customer.app.model.AccountReportObject;
import com.msvc_customer.app.model.CreditCardReportObject;
import com.msvc_customer.app.model.ReportProductsArrayResponse;
import com.msvc_report.app.clients.AccountClient;
import com.msvc_report.app.clients.CreditCardClient;
import com.msvc_report.app.services.ReportProductBankingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportProductBankingServiceImpl implements ReportProductBankingService {

    private final CreditCardClient creditCardClient;
    private final AccountClient accountClient;

    @Override
    public Mono<ReportProductsArrayResponse> getReportProductsBanking(String customerId) {
        log.info("get report products banking for customerId {}", customerId);
        Mono<List<AccountReportObject>> accountsMono =
                accountClient.getReportAccountByCustomerId(customerId)
                        .collectList();

        Mono<List<CreditCardReportObject>> cardsMono =
                creditCardClient.getReportByCustomerId(customerId)
                        .collectList();

        return Mono.zip(accountsMono, cardsMono)
                .map(tuple -> {
                    ReportProductsArrayResponse response = new ReportProductsArrayResponse();
                    response.setAccountReport(tuple.getT1());
                    response.setCreditCardReport(tuple.getT2());
                    return response;
                });
    }
}
