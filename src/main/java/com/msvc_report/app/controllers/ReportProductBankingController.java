package com.msvc_report.app.controllers;

import com.msvc_customer.app.api.ApiApi;
import com.msvc_customer.app.model.ReportProductsArrayResponse;
import com.msvc_report.app.services.ReportProductBankingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/api/v1/report")
public class ReportProductBankingController implements ApiApi {

    private final ReportProductBankingService reportProductBankingService;


    @GetMapping("/products/banking/{customerId}")
    @Override
    public Mono<ResponseEntity<ReportProductsArrayResponse>> _reportProductsBanking(@PathVariable String customerId, ServerWebExchange exchange) {
        return this.reportProductBankingService.getReportProductsBanking(customerId)
                .map(ResponseEntity::ok);
    }
}
