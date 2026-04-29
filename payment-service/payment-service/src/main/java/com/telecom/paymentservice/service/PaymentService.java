package com.telecom.paymentservice.service;

import com.telecom.paymentservice.client.BillingClientService;
import com.telecom.paymentservice.dto.BillStatusUpdateRequest;
import com.telecom.paymentservice.dto.BillStatusUpdateResponse;
import com.telecom.paymentservice.dto.PaymentRequest;
import com.telecom.paymentservice.dto.PaymentResponse;
import com.telecom.paymentservice.event.PaymentProcessedEvent;
import com.telecom.paymentservice.exception.PaymentException;
import com.telecom.paymentservice.model.AccountPayment;
import com.telecom.paymentservice.model.BillSummary;
import com.telecom.paymentservice.model.PaymentAllocation;
import com.telecom.paymentservice.producer.PaymentEventProducer;
import com.telecom.paymentservice.repository.AccountPaymentRepository;
import com.telecom.paymentservice.repository.BillSummaryRepository;
import com.telecom.paymentservice.repository.PaymentAllocationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final BillSummaryRepository       billSummaryRepository;
    private final AccountPaymentRepository    accountPaymentRepository;
    private final PaymentAllocationRepository paymentAllocationRepository;
    private final BillingClientService        billingClientService;  // ← updated
    private final PaymentEventProducer        paymentEventProducer;

    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing payment for invoiceNum: {}, accountNum: {}",
                request.getInvoiceNum(), request.getAccountNum());

        // Step 1 — Validate invoice exists and belongs to account
        BillSummary bill = billSummaryRepository
                .findByInvoiceNumAndAccountNum(
                        request.getInvoiceNum(),
                        request.getAccountNum())
                .orElseThrow(() -> new PaymentException(
                        "Invoice not found for invoiceNum: "
                                + request.getInvoiceNum()
                                + " accountNum: " + request.getAccountNum()));

        // Step 2 — Validate bill is not already fully paid
        if ("PAID".equals(bill.getBillStatus())) {
            throw new PaymentException(
                    "Invoice already fully paid: " + request.getInvoiceNum());
        }

        // Step 3 — Calculate remaining due after this payment
        BigDecimal currentBalance = bill.getBalanceOutMny();
        BigDecimal paymentAmt     = request.getAccountPaymentMny();
        BigDecimal remainingDue   = currentBalance.subtract(paymentAmt);

        // Step 4 — Determine payment status and bill status
        String paymentStatus = remainingDue.compareTo(BigDecimal.ZERO) <= 0
                ? "1" : "0";
        String billStatus    = remainingDue.compareTo(BigDecimal.ZERO) <= 0
                ? "PAID" : "PARTIAL";

        log.info("invoiceNum: {} | balance: {} | paid: {} | remaining: {} | status: {}",
                request.getInvoiceNum(), currentBalance,
                paymentAmt, remainingDue, billStatus);

        // Step 5 — Save AccountPayment
        AccountPayment payment = AccountPayment.builder()
                .accountNum(request.getAccountNum())
                .customerRef(request.getCustomerRef())
                .accountPaymentMny(paymentAmt)
                .accountPaymentDat(LocalDate.now())
                .createdDtm(LocalDateTime.now())
                .accountPaymentStatus(Short.parseShort(paymentStatus))
                .paymentOriginId(request.getPaymentOriginId())
                .depositBoo("N")
                .invoiceNum(request.getInvoiceNum())
                .build();

        AccountPayment saved = accountPaymentRepository.save(payment);
        log.info("AccountPayment saved with seq: {}", saved.getAccountPaymentSeq());

        // Step 6 — Save PaymentAllocation
        PaymentAllocation allocation = PaymentAllocation.builder()
                .billSeq(bill.getBillSeq())
                .accountPaymentSeq(saved.getAccountPaymentSeq())
                .accountNum(request.getAccountNum())
                .allocatedMny(paymentAmt)
                .allocationDtm(LocalDateTime.now())
                .allocationStatus((short) 1)
                .build();

        paymentAllocationRepository.save(allocation);
        log.info("PaymentAllocation saved for billSeq: {}", bill.getBillSeq());

        // Step 7 — Call BillingClientService (with Circuit Breaker)
        BillStatusUpdateRequest statusRequest = BillStatusUpdateRequest.builder()
                .invoiceNum(request.getInvoiceNum())
                .status(billStatus)
                .paidAmount(paymentAmt)
                .build();

        BillStatusUpdateResponse billUpdateResponse =
                billingClientService.updateBillStatus(statusRequest);
        log.info("Bill update response: {} for invoiceNum: {}",
                billUpdateResponse.getBillStatus(), request.getInvoiceNum());

        // Step 8 — Publish Kafka event
        PaymentProcessedEvent event = PaymentProcessedEvent.builder()
                .billSeq(bill.getBillSeq().longValue())
                .accountPaymentSeq(saved.getAccountPaymentSeq().longValue())
                .invoiceNum(request.getInvoiceNum())
                .accountNum(request.getAccountNum())
                .accountPaymentMny(paymentAmt)
                .remainingDue(remainingDue.max(BigDecimal.ZERO))
                .accountPaymentDat(LocalDate.now().toString())
                .accountPaymentStatus(paymentStatus)
                .build();

        paymentEventProducer.publishPaymentProcessedEvent(event);
        log.info("PaymentProcessedEvent published for invoiceNum: {}",
                request.getInvoiceNum());

        return PaymentResponse.builder()
                .accountPaymentSeq(saved.getAccountPaymentSeq().longValue())
                .invoiceNum(request.getInvoiceNum())
                .accountNum(request.getAccountNum())
                .accountPaymentMny(paymentAmt)
                .remainingDue(remainingDue.max(BigDecimal.ZERO))
                .accountPaymentStatus(paymentStatus)
                .message("Payment processed successfully")
                .build();
    }
}