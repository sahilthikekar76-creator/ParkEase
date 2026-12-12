package com.parkease.backend.payment.controller;

import com.parkease.backend.payment.dto.CreatePaymentRequest;
import com.parkease.backend.payment.dto.PaymentResponse;
import com.parkease.backend.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponse makePayment(@RequestBody CreatePaymentRequest request){
        return paymentService.makePayment(request);
    }

    @GetMapping("/{paymentId}")
    public PaymentResponse getPaymentById(@PathVariable Long paymentId){
        return paymentService.getPaymentById(paymentId);
    }

    @GetMapping("/booking/{bookingId}")
    public PaymentResponse getPaymentByBooking(@PathVariable Long bookingId){
        return paymentService.getPaymentByBooking(bookingId);
    }
}
