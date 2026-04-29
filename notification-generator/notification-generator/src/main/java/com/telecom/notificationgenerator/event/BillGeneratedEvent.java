package com.telecom.notificationgenerator.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillGeneratedEvent {

    private Long        billSeq;
    private String      invoiceNum;
    private String      accountNum;
    private BigDecimal  invoiceNetMny;
    private BigDecimal  invoiceTaxMny;
    private BigDecimal  balanceOutMny;
    private String      paymentDueDat;
    private String      billDtm;
    private String      transBilledToDtm;
}