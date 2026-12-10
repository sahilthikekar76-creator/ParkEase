package com.parkease.backend.service;

import com.parkease.backend.dto.CreatePaymentRequest;
import com.parkease.backend.dto.PaymentResponse;
import com.parkease.backend.dto.PaymentStatisticsResponse;
import com.parkease.backend.entity.PaymentStatus;

import java.util.List;

public interface PaymentService {
    PaymentResponse makePayment(CreatePaymentRequest request);

    PaymentResponse getPaymentById(Long paymentId);

    PaymentResponse getPaymentByBooking(Long bookingId);

    List<PaymentResponse>getAllPayments();
    PaymentResponse getPaymentByIdForAdmin(Long paymentId);

    List<PaymentResponse>getByPaymentStatus(PaymentStatus paymentStatus);

    PaymentStatisticsResponse getPaymentStatics();

}
