package com.parkease.backend.gate.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateGatesRequest {

    @NotEmpty
    private List<@Valid CreateGateRequest> gates;
}
