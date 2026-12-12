package com.parkease.backend.pricing.service;

import com.parkease.backend.pricing.strategy.PricingType;


import java.time.Duration;

public interface PricingService {
    double calculateFee(Duration duration, PricingType type);
}
