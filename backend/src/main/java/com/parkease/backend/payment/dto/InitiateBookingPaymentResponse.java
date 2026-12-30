
package com.parkease.backend.payment.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class InitiateBookingPaymentResponse {

    private Long bookingId;

    private String gatewayOrderId;

    private String merchantOrderId;

    private BigDecimal amount;

    private String currency;

    private String paymentStatus;

    private String checkoutUrl;
}
