package com.telecom.billingservice.repository;

import com.telecom.billingservice.model.BillSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface BillSummaryRepository extends JpaRepository<BillSummary, Integer> {

    Optional<BillSummary> findByInvoiceNum(String invoiceNum);

    @Modifying
    @Query("UPDATE BillSummary b SET b.billStatus = :status, " +
            "b.balanceOutMny = b.balanceOutMny - :paidAmount " +
            "WHERE b.invoiceNum = :invoiceNum")
    int updateStatusAndBalance(@Param("invoiceNum") String invoiceNum,
                               @Param("status")     String status,
                               @Param("paidAmount") BigDecimal paidAmount);
    @Query(value = "SELECT nextval('bss_core.bill_summary_bill_seq_seq')",
            nativeQuery = true)
    Integer getNextBillSeq();
}