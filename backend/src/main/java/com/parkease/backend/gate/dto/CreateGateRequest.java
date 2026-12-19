package com.parkease.backend.gate.dto;

import com.parkease.backend.gate.enums.GateType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateGateRequest {

    @NotBlank
    private String gateNumber;

    @NotNull
    private GateType gateType;

    @NotNull
    @Min(0)
    private Integer floorNumber;
}
