package com.telecom.billingservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "bill_summary", schema = "bss_core")
public class BillSummary {

    @Id
    @Column(name = "bill_seq")
    private Integer billSeq;

    @Column(name = "account_num", nullable = false, length = 20)
    private String accountNum;

    @Column(name = "bill_dtm")
    private LocalDate billDtm;

    @Column(name = "bill_type_id")
    private Integer billTypeId;

    @Column(name = "balance_fwd_mny", precision = 18, scale = 2)
    private BigDecimal balanceFwdMny;

    @Column(name = "invoice_net_mny", precision = 18, scale = 2)
    private BigDecimal invoiceNetMny;

    @Column(name = "invoice_tax_mny", precision = 18, scale = 2)
    private BigDecimal invoiceTaxMny;

    @Column(name = "payments_mny", precision = 18, scale = 2)
    private BigDecimal paymentsMny;

    @Column(name = "failed_payments_mny", precision = 18, scale = 2)
    private BigDecimal failedPaymentsMny;

    @Column(name = "adjustments_mny", precision = 18, scale = 2)
    private BigDecimal adjustmentsMny;

    @Column(name = "refunds_mny", precision = 18, scale = 2)
    private BigDecimal refundsMny;

    @Column(name = "balance_out_mny", precision = 18, scale = 2)
    private BigDecimal balanceOutMny;

    @Column(name = "outstanding_debt_mny", precision = 18, scale = 2)
    private BigDecimal outstandingDebtMny;

    @Column(name = "chase_debt_mny", precision = 18, scale = 2)
    private BigDecimal chaseDebtMny;

    @Column(name = "current_dispute_mny", precision = 18, scale = 2)
    private BigDecimal currentDisputeMny;

    @Column(name = "trans_billed_to_dtm")
    private LocalDate transBilledToDtm;

    @Column(name = "event_billed_to_dtm")
    private LocalDate eventBilledToDtm;

    @Column(name = "tax_point_dat")
    private LocalDate taxPointDat;

    @Column(name = "created_dtm", updatable = false)
    private LocalDateTime createdDtm;

    @Column(name = "payment_due_dat")
    private LocalDate paymentDueDat;

    @Column(name = "invoice_num", length = 30)
    private String invoiceNum;

    @Column(name = "bill_status", length = 20)
    private String billStatus;

    @PrePersist
    protected void onCreate() {
        if (this.createdDtm == null) {
            this.createdDtm = LocalDateTime.now();
        }
        if (this.billStatus == null) {
            this.billStatus = "UNPAID";
        }
    }
}