package com.telecom.paymentservice.repository;

import com.telecom.paymentservice.model.BillSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BillSummaryRepository extends JpaRepository<BillSummary, Integer> {

    Optional<BillSummary> findByInvoiceNumAndAccountNum(
            String invoiceNum, String accountNum);
}