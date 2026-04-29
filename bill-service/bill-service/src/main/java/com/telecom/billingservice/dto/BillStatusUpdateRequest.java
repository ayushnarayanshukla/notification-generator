package com.telecom.billingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillStatusUpdateRequest {

    private String     invoiceNum;
    private String     status;
    private BigDecimal paidAmount;
}