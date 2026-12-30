package com.parkease.backend.payment.dto;



import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InitiateBookingPaymentRequest {

    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;
}