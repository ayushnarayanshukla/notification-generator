package com.telecom.notificationgenerator.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.telecom.notificationgenerator.event.BillGeneratedEvent;
import com.telecom.notificationgenerator.event.PaymentProcessedEvent;
import com.telecom.notificationgenerator.model.NotificationLog;
import com.telecom.notificationgenerator.repository.NotificationLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationLogRepository notificationLogRepository;
    private final ObjectMapper              objectMapper;

    public void processBillNotification(BillGeneratedEvent event) {
        log.info("Processing bill notification for accountNum: {}, invoiceNum: {}",
                event.getAccountNum(), event.getInvoiceNum());
        try {
            String payload = objectMapper.writeValueAsString(event);

            NotificationLog notificationLog = NotificationLog.builder()
                    .notificationType("BILL")
                    .accountNum(event.getAccountNum())
                    .invoiceNum(event.getInvoiceNum())
                    .billSeq(event.getBillSeq().intValue())
                    .notificationStatus("SENT")
                    .notificationChannel("EMAIL")
                    .payloadJson(payload)
                    .build();

            notificationLogRepository.save(notificationLog);
            log.info("Bill notification saved successfully for invoiceNum: {}",
                    event.getInvoiceNum());

        } catch (JsonProcessingException e) {
            log.error("Failed to serialize BillGeneratedEvent for accountNum: {}",
                    event.getAccountNum(), e);
            saveFailedNotification("BILL", event.getAccountNum(),
                    event.getInvoiceNum(), event.getBillSeq().intValue(), null);
        }
    }

    public void processPaymentNotification(PaymentProcessedEvent event) {
        log.info("Processing payment notification for accountNum: {}, invoiceNum: {}",
                event.getAccountNum(), event.getInvoiceNum());
        try {
            String payload = objectMapper.writeValueAsString(event);

            NotificationLog notificationLog = NotificationLog.builder()
                    .notificationType("PAYMENT")
                    .accountNum(event.getAccountNum())
                    .invoiceNum(event.getInvoiceNum())
                    .billSeq(event.getBillSeq().intValue())
                    .accountPaymentSeq(event.getAccountPaymentSeq().intValue())
                    .notificationStatus("SENT")
                    .notificationChannel("EMAIL")
                    .payloadJson(payload)
                    .build();

            notificationLogRepository.save(notificationLog);
            log.info("Payment notification saved successfully for invoiceNum: {}",
                    event.getInvoiceNum());

        } catch (JsonProcessingException e) {
            log.error("Failed to serialize PaymentProcessedEvent for accountNum: {}",
                    event.getAccountNum(), e);
            saveFailedNotification("PAYMENT", event.getAccountNum(),
                    event.getInvoiceNum(), event.getBillSeq().intValue(),
                    event.getAccountPaymentSeq().intValue());
        }
    }

    private void saveFailedNotification(String type, String accountNum,
                                        String invoiceNum, Integer billSeq,
                                        Integer accountPaymentSeq) {
        try {
            NotificationLog failedLog = NotificationLog.builder()
                    .notificationType(type)
                    .accountNum(accountNum)
                    .invoiceNum(invoiceNum)
                    .billSeq(billSeq)
                    .accountPaymentSeq(accountPaymentSeq)
                    .notificationStatus("FAILED")
                    .notificationChannel("EMAIL")
                    .payloadJson("{\"error\": \"Failed to serialize event\"}")
                    .errorMsg("Serialization failed")
                    .build();

            notificationLogRepository.save(failedLog);
        } catch (Exception ex) {
            log.error("Failed to save failed notification log for accountNum: {}",
                    accountNum, ex);
        }
    }
}