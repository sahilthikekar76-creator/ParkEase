package com.parkease.backend.payment.webhook.service;

public interface PaymentWebhookSignatureVerifier {

    boolean verify(String payload, String signature);
}