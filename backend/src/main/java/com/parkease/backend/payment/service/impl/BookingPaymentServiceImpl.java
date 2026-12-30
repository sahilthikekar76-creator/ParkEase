
package com.parkease.backend.payment.service.impl;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.repository.BookingRepository;
import com.parkease.backend.payment.client.PaymentGatewayClient;
import com.parkease.backend.payment.dto.*;
import com.parkease.backend.payment.entity.BookingPayment;
import com.parkease.backend.payment.enums.BookingPaymentStatus;
import com.parkease.backend.payment.repository.BookingPaymentRepository;
import com.parkease.backend.payment.service.BookingPaymentService;
import com.parkease.backend.payment.service.BookingPaymentTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingPaymentServiceImpl implements BookingPaymentService {

    private final BookingPaymentTransactionService transactionService;
    private final PaymentGatewayClient paymentGatewayClient;
    private final BookingPaymentRepository bookingPaymentRepository;
    private final BookingRepository bookingRepository;

    @Override
    public InitiateBookingPaymentResponse initiatePayment(Long bookingId, PaymentMethod paymentMethod) {

        BookingPaymentCommand command =
                transactionService.preparePayment(bookingId,paymentMethod);

        CreateGatewayOrderRequest request =
                new CreateGatewayOrderRequest();

        request.setMerchantOrderId(command.getMerchantOrderId());
        request.setAmount(command.getAmount());
        request.setCurrency(command.getCurrency());
        request.setPaymentMethod(command.getPaymentMethod());

        GatewayPaymentInitiationResponse gatewayResponse =
                paymentGatewayClient.initiatePayment(
                        request,
                        command.getIdempotencyKey()
                );

        BookingPayment payment = bookingPaymentRepository
                .findByGatewayOrderId(gatewayResponse.getGatewayOrderId())
                .orElseGet(() -> {
                    BookingPayment newPayment = new BookingPayment();

                    Booking booking = bookingRepository.getReferenceById(
                            command.getBookingId()
                    );

                    newPayment.setBooking(booking);

                    return newPayment;
                });

        payment.setGatewayOrderId(gatewayResponse.getGatewayOrderId());
        payment.setMerchantOrderId(gatewayResponse.getMerchantOrderId());
        payment.setAmount(gatewayResponse.getAmount());
        payment.setCurrency(gatewayResponse.getCurrency());

        payment.setStatus(
                BookingPaymentStatus.valueOf(
                        gatewayResponse.getOrderStatus()
                )
        );

        bookingPaymentRepository.save(payment);

        return InitiateBookingPaymentResponse.builder()
                .bookingId(command.getBookingId())
                .gatewayOrderId(gatewayResponse.getGatewayOrderId())
                .merchantOrderId(gatewayResponse.getMerchantOrderId())
                .amount(gatewayResponse.getAmount())
                .currency(gatewayResponse.getCurrency())
                .paymentStatus(gatewayResponse.getTransactionStatus())
                .checkoutUrl(gatewayResponse.getCheckoutUrl())
                .build();
    }
}
