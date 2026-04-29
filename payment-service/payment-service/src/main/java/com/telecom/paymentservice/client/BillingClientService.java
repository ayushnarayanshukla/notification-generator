package com.telecom.paymentservice.client;

import com.telecom.paymentservice.dto.BillStatusUpdateRequest;
import com.telecom.paymentservice.dto.BillStatusUpdateResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class BillingClientService {

    private final BillingClient billingClient;

    @CircuitBreaker(name = "billingServiceCB", fallbackMethod = "updateBillStatusFallback")
    public BillStatusUpdateResponse updateBillStatus(BillStatusUpdateRequest request) {
        log.info("Calling billing-service to update status for invoiceNum: {}",
                request.getInvoiceNum());
        return billingClient.updateBillStatus(request);
    }

    // Fallback — called when circuit is OPEN or billing-service fails
    public BillStatusUpdateResponse updateBillStatusFallback(
            BillStatusUpdateRequest request, Exception ex) {
        log.error("Circuit breaker triggered for billing-service. " +
                "invoiceNum: {}, reason: {}", request.getInvoiceNum(), ex.getMessage());

        // Return degraded response — payment still processed
        // bill status update will be handled separately
        return BillStatusUpdateResponse.builder()
                .invoiceNum(request.getInvoiceNum())
                .billStatus("PENDING_UPDATE")
                .message("Billing service unavailable. " +
                        "Bill status will be updated when service recovers.")
                .build();
    }
}