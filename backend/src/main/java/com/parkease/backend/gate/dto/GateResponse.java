package com.parkease.backend.gate.dto;

import com.parkease.backend.gate.enums.GateType;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class GateResponse {

    private Long id;
    private String gateNumber;
    private GateType gateType;
    private Integer floorNumber;
}
