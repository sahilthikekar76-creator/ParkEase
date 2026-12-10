package com.parkease.backend.dto;

import com.parkease.backend.entity.SlotStatus;
import com.parkease.backend.strategy.pricing.PricingType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ParkingSlotResponse {
    private Long id;
    private String slotNumber;
    private SlotStatus status;
    private PricingType pricingType;
}
