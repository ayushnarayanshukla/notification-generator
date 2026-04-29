package com.telecom.billingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillRequest {

    private String     accountNum;
    private String     billDtm;
    private Integer    billTypeId;
    private BigDecimal balanceFwdMny;
    private BigDecimal invoiceNetMny;
    private BigDecimal invoiceTaxMny;
    private BigDecimal paymentsMny;
    private BigDecimal failedPaymentsMny;
    private BigDecimal adjustmentsMny;
    private BigDecimal refundsMny;
    private BigDecimal balanceOutMny;
    private BigDecimal outstandingDebtMny;
    private BigDecimal chaseDebtMny;
    private BigDecimal currentDisputeMny;
    private String     transBilledToDtm;
    private String     eventBilledToDtm;
    private String     taxPointDat;
    private String     paymentDueDat;
}