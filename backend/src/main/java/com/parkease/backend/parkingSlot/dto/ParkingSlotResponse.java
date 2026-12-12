package com.parkease.backend.parkingSlot.dto;

import com.parkease.backend.parkingSlot.enums.SlotStatus;
import com.parkease.backend.pricing.strategy.PricingType;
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
