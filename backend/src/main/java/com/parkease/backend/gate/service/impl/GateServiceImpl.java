package com.parkease.backend.gate.service.impl;


import com.parkease.backend.exception.InvalidRequestException;
import com.parkease.backend.exception.ResourceNotFoundException;
import com.parkease.backend.gate.dto.CreateGatesRequest;
import com.parkease.backend.gate.dto.GateResponse;
import com.parkease.backend.gate.entity.Gate;
import com.parkease.backend.gate.repository.GateRepository;
import com.parkease.backend.gate.service.GateService;
import com.parkease.backend.parkinglot.entity.ParkingLot;
import com.parkease.backend.parkinglot.repository.ParkingLotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GateServiceImpl implements GateService {

    private final GateRepository gateRepository;
    private final ParkingLotRepository parkingLotRepository;

    @Override
    public List<GateResponse> createGates(Long parkingLotId, CreateGatesRequest request) {
        ParkingLot parkingLot=parkingLotRepository.findById(parkingLotId).
                orElseThrow(()->new ResourceNotFoundException("Parking Lot not found"));

        List<Gate>gates=request.getGates().stream()
                .map(gateRequest-> {
                    boolean floorExists = parkingLot.getFloors()
                            .stream()
                            .anyMatch(floor ->
                                    floor.getFloorNumber()
                                            .equals(gateRequest.getFloorNumber())
                            );

                    if (!floorExists) {
                        throw new InvalidRequestException(
                                "Floor " + gateRequest.getFloorNumber()
                                        + " does not belong to this parking lot"
                        );
                    }
                    return Gate.builder()
                            .gateNumber(gateRequest.getGateNumber())
                            .gateType(gateRequest.getGateType())
                            .floorNumber(gateRequest.getFloorNumber())
                            .parkingLot(parkingLot)
                            .build();
                })
                .toList();

        List<Gate> savedGates = gateRepository.saveAll(gates);

        return savedGates.stream()
                .map(gate -> GateResponse.builder()
                        .id(gate.getId())
                        .gateNumber(gate.getGateNumber())
                        .gateType(gate.getGateType())
                        .floorNumber(gate.getFloorNumber())
                        .build())
                .toList();
    }
}
