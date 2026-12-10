package com.parkease.backend.service;

import com.parkease.backend.dto.CreateParkingLotRequest;
import com.parkease.backend.dto.ParkingLotResponse;
import com.parkease.backend.dto.ParkingSlotResponse;

import java.util.List;

public interface ParkingLotService {
    ParkingLotResponse createParkingLot(CreateParkingLotRequest request);
    List<ParkingSlotResponse>getParkingSlots(Long parkingLotid);
    List<ParkingLotResponse>getParkingLotsByCity(String city);
    List<ParkingLotResponse>getAllParkingLots();
}
