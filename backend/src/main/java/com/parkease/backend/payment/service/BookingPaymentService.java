package com.parkease.backend.payment.service;

import com.parkease.backend.payment.dto.InitiateBookingPaymentResponse;
import com.parkease.backend.payment.dto.PaymentMethod;

public interface BookingPaymentService {

    InitiateBookingPaymentResponse initiatePayment(Long bookingId, PaymentMethod paymentMethod);

}