package com.parkease.backend.payment.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class GatewayPaymentInitiationResponse {

    private String gatewayOrderId;

    private String gatewayPaymentId;

    private String merchantOrderId;

    private BigDecimal amount;

    private String currency;

    private String orderStatus;

    private String transactionStatus;

    private String checkoutUrl;
}