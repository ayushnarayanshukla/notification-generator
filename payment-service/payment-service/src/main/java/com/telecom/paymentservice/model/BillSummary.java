package com.telecom.paymentservice.model;

import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "bill_summary", schema = "bss_core")
public class BillSummary {

    @Id
    @Column(name = "bill_seq")
    private Integer billSeq;

    @Column(name = "invoice_num", length = 30)
    private String invoiceNum;

    @Column(name = "account_num", length = 20)
    private String accountNum;

    @Column(name = "balance_out_mny", precision = 18, scale = 2)
    private BigDecimal balanceOutMny;

    @Column(name = "bill_status", length = 20)
    private String billStatus;

    @Column(name = "payment_due_dat")
    private LocalDate paymentDueDat;
}