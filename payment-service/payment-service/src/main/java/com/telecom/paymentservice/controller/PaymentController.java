package com.telecom.paymentservice.controller;

import com.telecom.paymentservice.dto.PaymentRequest;
import com.telecom.paymentservice.dto.PaymentResponse;
import com.telecom.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<PaymentResponse> processPayment(
            @RequestBody PaymentRequest request) {
        log.info("Received payment request for invoiceNum: {}, accountNum: {}",
                request.getInvoiceNum(), request.getAccountNum());
        PaymentResponse response = paymentService.processPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}