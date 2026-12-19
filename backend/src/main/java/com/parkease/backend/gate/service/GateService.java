package com.parkease.backend.gate.service;

import com.parkease.backend.gate.dto.CreateGatesRequest;
import com.parkease.backend.gate.dto.GateResponse;

import java.util.List;

public interface GateService {

    List<GateResponse> createGates(Long parkingLotId, CreateGatesRequest request);

}
