package com.parkease.backend.service.impl;

import com.parkease.backend.dto.CreateParkingLotRequest;
import com.parkease.backend.dto.ParkingLotResponse;
import com.parkease.backend.dto.ParkingSlotResponse;
import com.parkease.backend.entity.ParkingLot;
import com.parkease.backend.entity.ParkingSlot;
import com.parkease.backend.entity.SlotStatus;
import com.parkease.backend.repository.ParkingLotRepository;
import com.parkease.backend.service.ParkingLotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingLotServiceImpl implements ParkingLotService {
    private final ParkingLotRepository parkingLotRepository;
    @Override
    public ParkingLotResponse createParkingLot(CreateParkingLotRequest request) {
        ParkingLot parkingLot= ParkingLot.builder()
                .name(request.getName())
                .address(request.getAddress())
                .city(request.getCity())
                .totalSlots(request.getTotalSlots())
                .build();
        for(int i=1;i<=request.getTotalSlots();i++){
            ParkingSlot slot=ParkingSlot.builder()
                    .slotNumber("A"+i)
                    .status(SlotStatus.AVAILABLE)
                    .parkingLot(parkingLot)
                    .build();
            parkingLot.getParkingSlots().add(slot);
        }
        ParkingLot savedParkingLot=parkingLotRepository.save(parkingLot);

        return ParkingLotResponse.builder()
                .id(savedParkingLot.getId())
                .name(savedParkingLot.getName())
                .address(savedParkingLot.getAddress())
                .city(savedParkingLot.getCity())
                .totalSlots(savedParkingLot.getTotalSlots())
                .build();
    }

    @Override
    public List<ParkingSlotResponse> getParkingSlots(Long parkingLotid) {
        ParkingLot parkingLot=parkingLotRepository.findById(parkingLotid).orElseThrow(()-> new RuntimeException("Parking lot not found"));
        return parkingLot.getParkingSlots().stream().map(slot->
                ParkingSlotResponse.builder()
                        .id(slot.getId())
                        .slotNumber(slot.getSlotNumber())
                        .status(slot.getStatus())
                        .build())
                .toList();
    }

    @Override
    public List<ParkingLotResponse> getParkingLotsByCity(String city) {
        List<ParkingLot>parkingLots=parkingLotRepository.findByCityIgnoreCase(city);
        return parkingLots.stream().map(
                parkingLot ->
                        ParkingLotResponse.builder()
                                .id(parkingLot.getId())
                                .name(parkingLot.getName())
                                .address(parkingLot.getAddress())
                                .city(parkingLot.getCity())
                                .totalSlots(parkingLot.getTotalSlots())
                                .build()
        ).toList() ;
    }

    @Override
    public List<ParkingLotResponse> getAllParkingLots() {
        return List.of();
    }
}
