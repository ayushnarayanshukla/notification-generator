package com.telecom.billingservice.service;

import com.telecom.billingservice.dto.BillRequest;
import com.telecom.billingservice.dto.BillResponse;
import com.telecom.billingservice.dto.BillStatusUpdateRequest;
import com.telecom.billingservice.event.BillGeneratedEvent;
import com.telecom.billingservice.model.BillSummary;
import com.telecom.billingservice.producer.BillingEventProducer;
import com.telecom.billingservice.repository.BillSummaryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Slf4j
@Service
@RequiredArgsConstructor
public class BillingService {

    private final BillSummaryRepository billSummaryRepository;
    private final BillingEventProducer  billingEventProducer;

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Transactional
    public BillResponse generateBill(BillRequest request) {
        log.info("Generating bill for accountNum: {}", request.getAccountNum());

        // Fetch next sequence value BEFORE insert — ONE nextval call only
        Integer nextSeq   = billSummaryRepository.getNextBillSeq();
        String invoiceNum = generateInvoiceNum(nextSeq);

        log.info("Generated billSeq: {}, invoiceNum: {}", nextSeq, invoiceNum);

        // Build entity with billSeq AND invoiceNum already set — ONE save only
        BillSummary bill = BillSummary.builder()
                .billSeq(nextSeq)                    // manually set — no @GeneratedValue
                .invoiceNum(invoiceNum)               // set in same shot
                .accountNum(request.getAccountNum())
                .billDtm(LocalDate.parse(request.getBillDtm(), DATE_FORMAT))
                .billTypeId(request.getBillTypeId())
                .balanceFwdMny(request.getBalanceFwdMny())
                .invoiceNetMny(request.getInvoiceNetMny())
                .invoiceTaxMny(request.getInvoiceTaxMny())
                .paymentsMny(request.getPaymentsMny())
                .failedPaymentsMny(request.getFailedPaymentsMny())
                .adjustmentsMny(request.getAdjustmentsMny())
                .refundsMny(request.getRefundsMny())
                .balanceOutMny(request.getBalanceOutMny())
                .outstandingDebtMny(request.getOutstandingDebtMny())
                .chaseDebtMny(request.getChaseDebtMny())
                .currentDisputeMny(request.getCurrentDisputeMny())
                .transBilledToDtm(LocalDate.parse(request.getTransBilledToDtm(), DATE_FORMAT))
                .eventBilledToDtm(request.getEventBilledToDtm() != null ?
                        LocalDate.parse(request.getEventBilledToDtm(), DATE_FORMAT) : null)
                .taxPointDat(request.getTaxPointDat() != null ?
                        LocalDate.parse(request.getTaxPointDat(), DATE_FORMAT) : null)
                .paymentDueDat(LocalDate.parse(request.getPaymentDueDat(), DATE_FORMAT))
                .billStatus("UNPAID")
                .build();

        // ONE save only — billSeq and invoiceNum both consistent
        BillSummary saved = billSummaryRepository.save(bill);

        log.info("Bill saved with billSeq: {}, invoiceNum: {}",
                saved.getBillSeq(), saved.getInvoiceNum());

        // Build Kafka event from saved entity — guaranteed consistent
        BillGeneratedEvent event = BillGeneratedEvent.builder()
                .billSeq(saved.getBillSeq().longValue())
                .invoiceNum(saved.getInvoiceNum())
                .accountNum(saved.getAccountNum())
                .invoiceNetMny(saved.getInvoiceNetMny())
                .invoiceTaxMny(saved.getInvoiceTaxMny())
                .balanceOutMny(saved.getBalanceOutMny())
                .paymentDueDat(saved.getPaymentDueDat().toString())
                .billDtm(saved.getBillDtm().toString())
                .transBilledToDtm(saved.getTransBilledToDtm().toString())
                .build();

        billingEventProducer.publishBillGeneratedEvent(event);

        return BillResponse.builder()
                .billSeq(saved.getBillSeq())
                .invoiceNum(saved.getInvoiceNum())
                .accountNum(saved.getAccountNum())
                .billStatus(saved.getBillStatus())
                .message("Bill generated successfully")
                .build();
    }

    @Transactional
    public BillResponse updateBillStatus(BillStatusUpdateRequest request) {
        log.info("Updating bill status for invoiceNum: {} to status: {}",
                request.getInvoiceNum(), request.getStatus());

        BillSummary bill = billSummaryRepository
                .findByInvoiceNum(request.getInvoiceNum())
                .orElseThrow(() -> new RuntimeException(
                        "Bill not found for invoiceNum: " + request.getInvoiceNum()));

        int updated = billSummaryRepository.updateStatusAndBalance(
                request.getInvoiceNum(),
                request.getStatus(),
                request.getPaidAmount());

        if (updated == 0) {
            throw new RuntimeException(
                    "Failed to update bill status for invoiceNum: "
                            + request.getInvoiceNum());
        }

        log.info("Bill status updated successfully for invoiceNum: {}",
                request.getInvoiceNum());

        return BillResponse.builder()
                .billSeq(bill.getBillSeq())
                .invoiceNum(bill.getInvoiceNum())
                .accountNum(bill.getAccountNum())
                .billStatus(request.getStatus())
                .message("Bill status updated successfully")
                .build();
    }

    private String generateInvoiceNum(Integer billSeq) {
        return String.format("INV-%08d", billSeq);
    }
}