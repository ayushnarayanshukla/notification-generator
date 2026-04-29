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
public class BillStatusUpdateResponse {
    private Integer    billSeq;
    private String     invoiceNum;
    private String     accountNum;
    private String     billStatus;
    private String     message;
}