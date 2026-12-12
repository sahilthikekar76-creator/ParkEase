package com.parkease.backend.payment.service;

import com.parkease.backend.payment.dto.CreatePaymentRequest;
import com.parkease.backend.payment.dto.PaymentResponse;
import com.parkease.backend.payment.dto.PaymentStatisticsResponse;
import com.parkease.backend.payment.entity.PaymentStatus;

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
