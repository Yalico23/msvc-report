package com.msvc_report.app.clients;

import com.msvc_customer.app.model.AccountReportObject;
import reactor.core.publisher.Flux;

public interface AccountClient {
    Flux<AccountReportObject> getReportAccountByCustomerId(String customerId);
}
