package com.parkease.backend.payment.service.impl;

import com.parkease.backend.exception.ResourceNotFoundException;
import com.parkease.backend.payment.entity.Payment;
import com.parkease.backend.payment.entity.PaymentStatus;
import com.parkease.backend.user.entity.User;
import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;
import com.parkease.backend.payment.dto.CreatePaymentRequest;
import com.parkease.backend.payment.dto.PaymentResponse;
import com.parkease.backend.payment.dto.PaymentStatisticsResponse;
import com.parkease.backend.exception.UserNotFoundException;
import com.parkease.backend.booking.repository.BookingRepository;
import com.parkease.backend.payment.repository.PaymentRepository;
import com.parkease.backend.user.repository.UserRepository;
import com.parkease.backend.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;

    private final BookingRepository bookingRepository;

    private final UserRepository userRepository;

    private PaymentResponse mapToPaymentRespomnse(Payment payment){
        return PaymentResponse.builder()
                .paymentId(payment.getId())
                .bookingId(payment.getBooking().getId())
                .amount(payment.getAmount())
                .paymentMethod(payment.getPaymentMethod())
                .paymentStatus(payment.getPaymentStatus())
                .paymentTime(payment.getPaymentTime())
                .transactionId(payment.getTransactionId())
                .build();
    }


    @Override
    public PaymentResponse makePayment(CreatePaymentRequest request) {
        String email= SecurityContextHolder.getContext().getAuthentication().getName();

        User user=userRepository.findByEmail(email).orElseThrow(
                ()->new UserNotFoundException("User not found")
        );
        Booking booking=bookingRepository.findByIdAndUser(request.getBookingId(), user)
                .orElseThrow(
                        ()->new ResourceNotFoundException("Booking not found")
                );
        if(booking.getStatus()!= BookingStatus.COMPLETED)throw new RuntimeException("Complete booking before Payment");

        paymentRepository.findByBooking(booking)
                .ifPresent(payment->{
                    throw new RuntimeException("Paymenet already exists");
                });

        Payment payment=Payment.builder()
                .booking(booking)
                .amount(booking.getParkingFee())
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus(PaymentStatus.SUCCESS)
                .paymentTime(LocalDateTime.now())
                .transactionId(UUID.randomUUID().toString())
                .build();

        Payment savedpayment=paymentRepository.save(payment);

        return mapToPaymentRespomnse(savedpayment);
    }

    @Override
    public PaymentResponse getPaymentById(Long paymentId) {
        String email= SecurityContextHolder.getContext().getAuthentication().getName();

        User user=userRepository.findByEmail(email).orElseThrow(
                ()->new UserNotFoundException("User not found")
        );

        Payment payment=paymentRepository.findByIdAndBookingUser(paymentId,user).orElseThrow(
                ()->new RuntimeException("Payment not found")
        );

        return mapToPaymentRespomnse(payment);
    }

    @Override
    public PaymentResponse getPaymentByBooking(Long bookingId) {
        String email= SecurityContextHolder.getContext().getAuthentication().getName();

        User user=userRepository.findByEmail(email).orElseThrow(
                ()->new UserNotFoundException("User not found")
        );
        Booking booking=bookingRepository.findByIdAndUser(bookingId,user).orElseThrow(
                ()->new RuntimeException("Booking not found")
        );
        Payment payment=paymentRepository.findByBooking(booking).orElseThrow(
                ()->new RuntimeException("Payment not found")
        );
        return mapToPaymentRespomnse(payment);

    }

    @Override
    public List<PaymentResponse> getAllPayments() {
        List<Payment>payments=paymentRepository.findAll();
        return payments.stream().map(this::mapToPaymentRespomnse).toList();
    }

    @Override
    public PaymentResponse getPaymentByIdForAdmin(Long paymentId) {
        Payment payment=paymentRepository.findById(paymentId).orElseThrow(
                ()->new RuntimeException("Payment not found")
        );
        return mapToPaymentRespomnse(payment);
    }

    @Override
    public List<PaymentResponse> getByPaymentStatus(PaymentStatus paymentStatus) {
        List<Payment>payments=paymentRepository.findByPaymentStatus(paymentStatus);
        return payments.stream().map(this::mapToPaymentRespomnse).toList();
    }

    @Override
    public PaymentStatisticsResponse getPaymentStatics() {
        return PaymentStatisticsResponse.builder()
                .totalPayments(paymentRepository.count())
                .successfulPayments(
                        paymentRepository.countByPaymentStatus(PaymentStatus.SUCCESS)
                )
                .pendingPayments(
                        paymentRepository.countByPaymentStatus(PaymentStatus.PENDING)
                )
                .failedPayments(
                        paymentRepository.countByPaymentStatus(PaymentStatus.FAILED)
                )
                .totalRevenue(
                        paymentRepository.getTotalRevenue()
                ).build();
    }
}
