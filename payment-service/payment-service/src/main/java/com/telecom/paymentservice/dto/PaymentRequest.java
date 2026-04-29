package com.telecom.paymentservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PaymentRequest {
    private String     invoiceNum;
    private String     accountNum;
    private BigDecimal accountPaymentMny;
    private Integer    paymentOriginId;
    private String     customerRef;
}