package com.parkease.backend.payment.service;

import com.parkease.backend.payment.dto.BookingPaymentCommand;
import com.parkease.backend.payment.dto.PaymentMethod;

public interface BookingPaymentTransactionService {

    BookingPaymentCommand preparePayment(Long bookingId, PaymentMethod paymentMethod);

}