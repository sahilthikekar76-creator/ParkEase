package com.parkease.backend.pricing.strategy;

import java.time.Duration;

public interface PricingStrategy {
    PricingType getPricingType();

    double calculateFee(Duration duration);
}

