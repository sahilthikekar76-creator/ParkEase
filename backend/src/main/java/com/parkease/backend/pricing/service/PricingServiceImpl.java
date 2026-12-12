package com.parkease.backend.pricing.service;

import com.parkease.backend.pricing.strategy.PricingStrategy;
import com.parkease.backend.pricing.strategy.PricingType;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PricingServiceImpl implements PricingService {
    private final Map<PricingType, PricingStrategy>strategies;

    public PricingServiceImpl(List<PricingStrategy>strategyList){
        this.strategies=strategyList.stream()
                .collect(Collectors.toMap(
                        PricingStrategy::getPricingType,
                        Function.identity()
                ));
    }
    @Override
    public double calculateFee(Duration duration, PricingType type) {
        PricingStrategy pricingStrategy=strategies.get(type);

        if(pricingStrategy==null)throw new IllegalArgumentException("No Pricing Strategy Found");

        return pricingStrategy.calculateFee(duration);
    }
}
