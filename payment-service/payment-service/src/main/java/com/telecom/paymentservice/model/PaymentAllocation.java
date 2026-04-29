package com.telecom.paymentservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "payment_allocation", schema = "bss_core")
public class PaymentAllocation {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "allocation_seq_gen")
    @SequenceGenerator(
            name         = "allocation_seq_gen",
            sequenceName = "bss_core.payment_allocation_allocation_seq_seq",
            allocationSize = 1
    )
    @Column(name = "allocation_seq")
    private Long allocationSeq;

    @Column(name = "bill_seq", nullable = false)
    private Integer billSeq;

    @Column(name = "account_payment_seq", nullable = false)
    private Integer accountPaymentSeq;

    @Column(name = "account_num", nullable = false)
    private String accountNum;

    @Column(name = "allocated_mny", nullable = false, precision = 18, scale = 2)
    private BigDecimal allocatedMny;

    @Column(name = "allocation_dtm", nullable = false)
    private LocalDateTime allocationDtm;

    @Column(name = "allocation_status", nullable = false)
    private Short allocationStatus;    // smallint → Short, default 1 = active
}