
package com.parkease.backend.parkingSlot.dto;

import com.parkease.backend.parkingSlot.enums.SlotSize;
import com.parkease.backend.pricing.strategy.PricingType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateParkingSlotRequest {

    @NotBlank
    private String slotNumber;

    @NotNull
    private SlotSize slotSize;

    @NotNull
    private PricingType pricingType;
}
