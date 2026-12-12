package com.parkease.backend.payment.dto;

import com.parkease.backend.payment.entity.PaymentMethod;
import lombok.Data;

@Data
public class CreatePaymentRequest {
    private Long bookingId;
    private PaymentMethod paymentMethod;
}
