package com.telecom.billingservice.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillGeneratedEvent {

    private Long       billSeq;
    private String     invoiceNum;
    private String     accountNum;
    private BigDecimal invoiceNetMny;
    private BigDecimal invoiceTaxMny;
    private BigDecimal balanceOutMny;
    private String     paymentDueDat;
    private String     billDtm;
    private String     transBilledToDtm;
}