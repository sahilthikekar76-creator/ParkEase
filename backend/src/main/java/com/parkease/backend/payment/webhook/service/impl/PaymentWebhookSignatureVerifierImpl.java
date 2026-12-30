package com.parkease.backend.payment.webhook.service.impl;

import com.parkease.backend.payment.webhook.service.PaymentWebhookSignatureVerifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

@Component
public class PaymentWebhookSignatureVerifierImpl
        implements PaymentWebhookSignatureVerifier {

    @Value("${payment.gateway.webhook.secret}")
    private String webhookSecret;

    @Override
    public boolean verify(String payload, String signature) {

        if (payload == null || signature == null
                || !signature.startsWith("sha256=")) {
            return false;
        }

        try {
            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec key = new SecretKeySpec(
                    webhookSecret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );

            mac.init(key);

            byte[] expectedHash = mac.doFinal(
                    payload.getBytes(StandardCharsets.UTF_8)
            );

            String expectedSignature =
                    "sha256=" + HexFormat.of().formatHex(expectedHash);

            return MessageDigest.isEqual(
                    expectedSignature.getBytes(StandardCharsets.UTF_8),
                    signature.getBytes(StandardCharsets.UTF_8)
            );

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to verify webhook signature", e
            );
        }
    }
}