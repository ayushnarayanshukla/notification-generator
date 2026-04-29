package com.telecom.notificationgenerator.consumer;

import com.telecom.notificationgenerator.event.BillGeneratedEvent;
import com.telecom.notificationgenerator.event.PaymentProcessedEvent;
import com.telecom.notificationgenerator.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationConsumer {

    private final NotificationService notificationService;

    @KafkaListener(
            topics   = "bill.generated",
            groupId  = "notification-group",
            containerFactory = "billKafkaListenerContainerFactory"
    )
    public void consumeBillEvent(BillGeneratedEvent event) {
        log.info("Received bill event from Kafka for accountNum: {}", event.getAccountNum());
        notificationService.processBillNotification(event);
    }

    @KafkaListener(
            topics   = "payment.processed",
            groupId  = "notification-group",
            containerFactory = "paymentKafkaListenerContainerFactory"
    )
    public void consumePaymentEvent(PaymentProcessedEvent event) {
        log.info("Received payment event from Kafka for accountNum: {}", event.getAccountNum());
        notificationService.processPaymentNotification(event);
    }
}