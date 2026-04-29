package com.telecom.notificationgenerator.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentProcessedEvent {

    private Long       billSeq;
    private String     invoiceNum;
    private String     accountNum;
    private Long       accountPaymentSeq;
    private BigDecimal accountPaymentMny;
    private BigDecimal remainingDue;
    private String     accountPaymentDat;
    private String     accountPaymentStatus;
}