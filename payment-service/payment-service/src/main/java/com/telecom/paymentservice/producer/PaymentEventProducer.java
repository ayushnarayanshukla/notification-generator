package com.telecom.paymentservice.producer;

import com.telecom.paymentservice.event.PaymentProcessedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentEventProducer {

    private final KafkaTemplate<String, PaymentProcessedEvent> paymentKafkaTemplate;

    @Value("${kafka.topics.payment-processed}")
    private String paymentProcessedTopic;

    public void publishPaymentProcessedEvent(PaymentProcessedEvent event) {
        log.info("Publishing PaymentProcessedEvent to topic: {} for invoiceNum: {}",
                paymentProcessedTopic, event.getInvoiceNum());
        paymentKafkaTemplate.send(
                paymentProcessedTopic,
                event.getAccountNum(),   // accountNum as partition key
                event);
        log.info("PaymentProcessedEvent published successfully for invoiceNum: {}",
                event.getInvoiceNum());
    }
}