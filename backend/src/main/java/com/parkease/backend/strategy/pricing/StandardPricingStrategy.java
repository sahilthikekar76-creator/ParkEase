package com.parkease.backend.strategy.pricing;

import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class StandardPricingStrategy implements PricingStrategy{
    private static final double hourlyRate=20.0;

    @Override
    public PricingType getPricingType() {
        return PricingType.STANDARD;
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours=(long)Math.ceil(duration.toMillis()/3600000.0);
        return hourlyRate*hours;
    }

}
