package com.telecom.notificationgenerator.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "notification_log", schema = "bss_core")
public class NotificationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "notification_seq_gen")
    @SequenceGenerator(
            name           = "notification_seq_gen",
            sequenceName   = "bss_core.notification_log_notification_seq_seq",
            allocationSize = 1
    )
    @Column(name = "notification_seq")
    private Long notificationSeq;

    @Column(name = "notification_type", nullable = false, length = 10)
    private String notificationType;

    @Column(name = "account_num", nullable = false, length = 20)
    private String accountNum;

    @Column(name = "invoice_num", nullable = false, length = 30)
    private String invoiceNum;

    @Column(name = "bill_seq", nullable = false)
    private Integer billSeq;

    @Column(name = "account_payment_seq")
    private Integer accountPaymentSeq;

    @Column(name = "notification_dtm", nullable = false)
    private LocalDateTime notificationDtm;

    @Column(name = "notification_status", nullable = false, length = 10)
    private String notificationStatus;

    @Column(name = "notification_channel", nullable = false, length = 20)
    private String notificationChannel;

    @Column(name = "payload_json", nullable = false, columnDefinition = "TEXT")
    private String payloadJson;

    @Column(name = "error_msg", length = 255)
    private String errorMsg;

    @PrePersist
    protected void onCreate() {
        if (this.notificationDtm == null) {
            this.notificationDtm = LocalDateTime.now();
        }
        if (this.notificationStatus == null) {
            this.notificationStatus = "SENT";
        }
        if (this.notificationChannel == null) {
            this.notificationChannel = "EMAIL";
        }
    }
}