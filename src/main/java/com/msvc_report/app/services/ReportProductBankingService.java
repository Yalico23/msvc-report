package com.msvc_report.app.services;

import com.msvc_customer.app.model.ReportProductsArrayResponse;
import reactor.core.publisher.Mono;

public interface ReportProductBankingService {

    Mono<ReportProductsArrayResponse> getReportProductsBanking(String customerId);

}
