package com.parkease.backend.payment.controller;

import com.parkease.backend.payment.dto.PaymentResponse;
import com.parkease.backend.payment.dto.PaymentStatisticsResponse;
import com.parkease.backend.payment.entity.PaymentStatus;
import com.parkease.backend.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/payments")
@RequiredArgsConstructor
public class AdminPaymentController {
    private final PaymentService paymentService;

    @GetMapping
    public List<PaymentResponse>getAllPayments(){
        return paymentService.getAllPayments();
    }

    @GetMapping("/{paymentId}")
    public PaymentResponse getPaymentById(@PathVariable Long paymentId){
        return paymentService.getPaymentByIdForAdmin(paymentId);
    }

    @GetMapping("/status/{status}")
    public List<PaymentResponse>getByPaymentStatus(@PathVariable PaymentStatus status){
        return paymentService.getByPaymentStatus(status);
    }

    @GetMapping("/statistics")
    public PaymentStatisticsResponse getPaymentStatistics(){
        return paymentService.getPaymentStatics();
    }
}
