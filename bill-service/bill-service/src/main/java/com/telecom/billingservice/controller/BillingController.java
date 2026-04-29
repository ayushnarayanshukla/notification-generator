package com.telecom.billingservice.controller;

import com.telecom.billingservice.dto.BillRequest;
import com.telecom.billingservice.dto.BillResponse;
import com.telecom.billingservice.dto.BillStatusUpdateRequest;
import com.telecom.billingservice.service.BillingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping("/generate")
    public ResponseEntity<BillResponse> generateBill(@RequestBody BillRequest request) {
        log.info("Received bill generation request for accountNum: {}", request.getAccountNum());
        BillResponse response = billingService.generateBill(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/status")
    public ResponseEntity<BillResponse> updateBillStatus(
            @RequestBody BillStatusUpdateRequest request) {
        log.info("Received status update request for invoiceNum: {}", request.getInvoiceNum());
        BillResponse response = billingService.updateBillStatus(request);
        return ResponseEntity.ok(response);
    }
}