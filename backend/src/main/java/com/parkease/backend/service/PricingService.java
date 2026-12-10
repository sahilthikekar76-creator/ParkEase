package com.parkease.backend.service;

import com.parkease.backend.strategy.pricing.PricingType;


import java.time.Duration;

public interface PricingService {
    double calculateFee(Duration duration, PricingType type);
}
