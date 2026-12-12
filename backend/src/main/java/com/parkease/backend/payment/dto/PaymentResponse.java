package com.parkease.backend.payment.dto;

import com.parkease.backend.payment.entity.PaymentMethod;
import com.parkease.backend.payment.entity.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class PaymentResponse {
    private Long paymentId;

    private Long bookingId;

    private Double amount;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private LocalDateTime paymentTime;

    private String transactionId;
}
