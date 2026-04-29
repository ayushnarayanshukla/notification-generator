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
public class BillStatusUpdateRequest {
    private String     invoiceNum;
    private String     status;      // "PAID" or "PARTIAL"
    private BigDecimal paidAmount;
}