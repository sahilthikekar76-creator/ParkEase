package com.parkease.backend.payment.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class GatewayOrderResponse {

    private String gatewayOrderId;

    private String merchantOrderId;

    private BigDecimal amount;

    private String currency;

    private String status;

    private String checkoutUrl;

    private LocalDateTime createdAt;

    private LocalDateTime expiresAt;
}
