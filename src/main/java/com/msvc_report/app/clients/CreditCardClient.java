package com.msvc_report.app.clients;

import com.msvc_customer.app.model.CreditCardReportObject;
import reactor.core.publisher.Flux;

public interface CreditCardClient {
    Flux<CreditCardReportObject> getReportByCustomerId(String customerId);
}
