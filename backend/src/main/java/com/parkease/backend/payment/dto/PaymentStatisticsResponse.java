package com.parkease.backend.payment.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentStatisticsResponse {
    private long totalPayments;
    private long successfulPayments;
    private long pendingPayments;
    private long failedPayments;
    private Double totalRevenue;
}
