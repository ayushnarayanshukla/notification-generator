package com.telecom.apigateway.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    private static final Logger log = LoggerFactory.getLogger(FallbackController.class);

    @PostMapping("/billing")
    public ResponseEntity<Map<String, Object>> billingFallback() {
        log.error("Billing service is unavailable — circuit breaker triggered");
        return buildResponse("billing-service",
                "Billing service is currently unavailable. Please try again later.");
    }

    @PostMapping("/payment")
    public ResponseEntity<Map<String, Object>> paymentFallback() {
        log.error("Payment service is unavailable — circuit breaker triggered");
        return buildResponse("payment-service",
                "Payment service is currently unavailable. Please try again later.");
    }

    @PostMapping("/notification")
    public ResponseEntity<Map<String, Object>> notificationFallback() {
        log.error("Notification service is unavailable — circuit breaker triggered");
        return buildResponse("notification-generator",
                "Notification service is currently unavailable. Please try again later.");
    }

    private ResponseEntity<Map<String, Object>> buildResponse(
            String service, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now().toString());
        body.put("status",    HttpStatus.SERVICE_UNAVAILABLE.value());
        body.put("service",   service);
        body.put("message",   message);
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
    }
}