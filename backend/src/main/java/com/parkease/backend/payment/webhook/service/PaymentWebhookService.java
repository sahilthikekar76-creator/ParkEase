package com.parkease.backend.payment.webhook.service;

public interface PaymentWebhookService {
    void handleWebhook(String rawPayload, String signature);
}
