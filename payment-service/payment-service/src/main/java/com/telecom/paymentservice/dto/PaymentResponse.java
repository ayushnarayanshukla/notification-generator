package com.telecom.paymentservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private Long       accountPaymentSeq;
    private String     invoiceNum;
    private String     accountNum;
    private BigDecimal accountPaymentMny;
    private BigDecimal remainingDue;
    private String     accountPaymentStatus;  // "1" = CREATED, "0" = PENDING
    private String     message;
}