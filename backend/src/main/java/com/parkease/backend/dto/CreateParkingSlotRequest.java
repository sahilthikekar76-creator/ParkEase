package com.parkease.backend.dto;

import com.parkease.backend.strategy.pricing.PricingType;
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
    private PricingType pricingType;
}
