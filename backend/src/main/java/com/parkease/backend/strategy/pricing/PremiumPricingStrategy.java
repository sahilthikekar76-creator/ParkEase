package com.parkease.backend.strategy.pricing;

import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class PremiumPricingStrategy implements PricingStrategy{
    private static final double hourlyRate=40.0;
    @Override
    public PricingType getPricingType() {
        return PricingType.PREMIUM;
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours=(long)Math.ceil(duration.toMillis()/3600000.0);
        return hours*hourlyRate;
    }
}
