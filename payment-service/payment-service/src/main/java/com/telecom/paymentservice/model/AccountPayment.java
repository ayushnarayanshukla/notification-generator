package com.telecom.paymentservice.model;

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
@Table(name = "account_payment", schema = "bss_core")
public class AccountPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_payment_seq_gen")
    @SequenceGenerator(
            name           = "account_payment_seq_gen",
            sequenceName   = "bss_core.account_payment_account_payment_seq_seq",
            allocationSize = 1
    )
    @Column(name = "account_payment_seq")
    private Integer accountPaymentSeq;

    @Column(name = "account_num", nullable = false, length = 20)
    private String accountNum;

    @Column(name = "customer_ref", nullable = false, length = 20)
    private String customerRef;

    @Column(name = "physical_payment_seq")
    private Integer physicalPaymentSeq;

    @Column(name = "account_payment_mny", nullable = false, precision = 18, scale = 2)
    private BigDecimal accountPaymentMny;

    @Column(name = "account_payment_dat", nullable = false)
    private LocalDate accountPaymentDat;

    @Column(name = "created_dtm", nullable = false)
    private LocalDateTime createdDtm;

    @Column(name = "account_payment_status", nullable = false)
    private Short accountPaymentStatus;   // smallint → Short in Java

    @Column(name = "account_payment_txt", length = 255)
    private String accountPaymentTxt;

    @Column(name = "account_payment_ref", length = 40)
    private String accountPaymentRef;

    @Column(name = "payment_origin_id", nullable = false)
    private Integer paymentOriginId;

    @Column(name = "deposit_boo", nullable = false, length = 1)
    private String depositBoo;            // 'Y' or 'N'

    @Column(name = "cancelled_dtm")
    private LocalDateTime cancelledDtm;

    @Column(name = "failed_dtm")
    private LocalDateTime failedDtm;

    @Column(name = "invoice_num", length = 30)
    private String invoiceNum;
}