package com.parkease.backend.payment.client;

import com.parkease.backend.payment.dto.CreateGatewayOrderRequest;
import com.parkease.backend.payment.dto.GatewayPaymentInitiationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class PaymentGatewayClient {

    private final RestClient paymentGatewayRestClient;

    @Value("${payment.gateway.api-key}")
    private String apiKey;

    public GatewayPaymentInitiationResponse initiatePayment(
            CreateGatewayOrderRequest request,
            String idempotencyKey
    ) {

        return paymentGatewayRestClient.post()
                .uri("/api/payments/initiate")
                .header("X-API-KEY", apiKey)
                .header("Idempotency-Key", idempotencyKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(GatewayPaymentInitiationResponse.class);
    }
}