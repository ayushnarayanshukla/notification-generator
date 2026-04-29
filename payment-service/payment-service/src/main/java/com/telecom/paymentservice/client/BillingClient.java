package com.telecom.paymentservice.client;

import com.telecom.paymentservice.dto.BillStatusUpdateRequest;
import com.telecom.paymentservice.dto.BillStatusUpdateResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "billing-service")
public interface BillingClient {

    @PutMapping("/billing/status")
    BillStatusUpdateResponse updateBillStatus(
            @RequestBody BillStatusUpdateRequest request);
}