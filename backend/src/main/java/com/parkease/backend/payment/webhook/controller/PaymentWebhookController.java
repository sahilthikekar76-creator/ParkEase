package com.parkease.backend.payment.webhook.controller;

import com.parkease.backend.payment.webhook.service.PaymentWebhookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/gateway")
@RequiredArgsConstructor
public class PaymentWebhookController {

    private final PaymentWebhookService paymentWebhookService;

    @PostMapping
    public ResponseEntity<Void> receiveWebhook(
            @RequestBody String rawPayload,
            @RequestHeader("X-Gateway-Signature") String signature
    ) {

        paymentWebhookService.handleWebhook(rawPayload, signature);

        return ResponseEntity.ok().build();
    }
}
