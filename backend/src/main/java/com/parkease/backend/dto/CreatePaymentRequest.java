package com.parkease.backend.dto;

import com.parkease.backend.entity.PaymentMethod;
import lombok.Data;

@Data
public class CreatePaymentRequest {
    private Long bookingId;
    private PaymentMethod paymentMethod;
}
