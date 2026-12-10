package com.parkease.backend.strategy.pricing;

import java.time.Duration;

public interface PricingStrategy {
    PricingType getPricingType();

    double calculateFee(Duration duration);
}

