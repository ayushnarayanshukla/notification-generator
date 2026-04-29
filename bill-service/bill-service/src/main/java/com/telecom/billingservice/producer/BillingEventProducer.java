package com.telecom.billingservice.producer;

import com.telecom.billingservice.event.BillGeneratedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BillingEventProducer {

    private final KafkaTemplate<String, BillGeneratedEvent> billKafkaTemplate;

    @Value("${kafka.topics.bill-generated}")
    private String billGeneratedTopic;

    public void publishBillGeneratedEvent(BillGeneratedEvent event) {
        log.info("Publishing BillGeneratedEvent to topic: {} for invoiceNum: {}",
                billGeneratedTopic, event.getInvoiceNum());
        billKafkaTemplate.send(billGeneratedTopic, event.getAccountNum(), event);
        log.info("BillGeneratedEvent published successfully for invoiceNum: {}",
                event.getInvoiceNum());
    }
}