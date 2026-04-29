package com.telecom.paymentservice.repository;

import com.telecom.paymentservice.model.AccountPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountPaymentRepository extends JpaRepository<AccountPayment, Integer> {
}