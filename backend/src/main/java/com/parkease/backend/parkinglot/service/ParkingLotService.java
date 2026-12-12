package com.parkease.backend.parkinglot.service;

import com.parkease.backend.parkinglot.dto.CreateParkingLotRequest;
import com.parkease.backend.parkinglot.dto.ParkingLotResponse;
import com.parkease.backend.parkingSlot.dto.ParkingSlotResponse;

import java.util.List;

public interface ParkingLotService {
    ParkingLotResponse createParkingLot(CreateParkingLotRequest request);
    List<ParkingSlotResponse>getParkingSlots(Long parkingLotid);
    List<ParkingLotResponse>getParkingLotsByCity(String city);
    List<ParkingLotResponse>getAllParkingLots();
}
