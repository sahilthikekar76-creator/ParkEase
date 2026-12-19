package com.parkease.backend.booking.dto;

import com.parkease.backend.vehicle.enums.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateBookingRequest {
    @NotNull
    private Long entryGateId;

    @NotBlank
    private String vehicleNumber;

    @NotNull
    private VehicleType vehicleType;
}
