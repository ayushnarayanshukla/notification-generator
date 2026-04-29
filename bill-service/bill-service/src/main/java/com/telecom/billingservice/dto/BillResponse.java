package com.telecom.billingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillResponse {

    private Integer billSeq;
    private String  invoiceNum;
    private String  accountNum;
    private String  billStatus;
    private String  message;
}