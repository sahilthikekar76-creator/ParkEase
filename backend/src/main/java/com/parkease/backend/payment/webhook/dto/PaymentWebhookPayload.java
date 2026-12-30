package com.parkease.backend.payment.webhook.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentWebhookPayload {

    private String eventId;

    private String eventType;

    private String gatewayOrderId;

    private String gatewayPaymentId;

    private String merchantOrderId;

    private BigDecimal amount;

    private String currency;

    private String transactionStatus;

    private LocalDateTime occurredAt;
}
