package com.parkease.backend.gate.controller;

import com.parkease.backend.gate.dto.CreateGatesRequest;
import com.parkease.backend.gate.dto.GateResponse;
import com.parkease.backend.gate.service.GateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/parking-lots/{parkingLotId}/gates")
@RequiredArgsConstructor
public class GateController {

    private final GateService gateService;

    @PostMapping
    public List<GateResponse> createGates(
            @PathVariable Long parkingLotId,
            @Valid @RequestBody CreateGatesRequest request
    ) {
        return gateService.createGates(parkingLotId, request);
    }
}
