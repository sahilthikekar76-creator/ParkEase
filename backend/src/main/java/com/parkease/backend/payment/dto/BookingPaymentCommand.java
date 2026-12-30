package com.parkease.backend.payment.dto;


import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BookingPaymentCommand {

    private Long bookingId;

    private String merchantOrderId;

    private String idempotencyKey;

    private BigDecimal amount;

    private String currency;

    private PaymentMethod paymentMethod;
}