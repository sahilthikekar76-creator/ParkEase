package com.parkease.backend.parkinglot.service.impl;

import com.parkease.backend.floor.entity.Floor;
import com.parkease.backend.parkingSlot.dto.CreateParkingSlotRequest;
import com.parkease.backend.parkingSlot.dto.ParkingSlotResponse;
import com.parkease.backend.parkinglot.dto.CreateParkingLotRequest;
import com.parkease.backend.parkinglot.dto.ParkingLotResponse;
import com.parkease.backend.parkinglot.entity.ParkingLot;
import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.parkingSlot.enums.SlotStatus;
import com.parkease.backend.floor.dto.CreateFloorRequest;
import com.parkease.backend.parkinglot.repository.ParkingLotRepository;
import com.parkease.backend.parkinglot.service.ParkingLotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingLotServiceImpl implements ParkingLotService {
    private final ParkingLotRepository parkingLotRepository;
    @Override
    public ParkingLotResponse createParkingLot(CreateParkingLotRequest request) {

        int totalFloors=request.getFloors().size();
        int totalSlots=request.getFloors()
                .stream()
                .mapToInt(floor->floor.getSlots().size())
                .sum();
        /*if(!request.getTotalSlots().equals(request.getSlots().size())){
            throw new IllegalArgumentException( "Total slots must match the number of slot details provided");
        }*/

        ParkingLot parkingLot= ParkingLot.builder()
                .name(request.getName())
                .address(request.getAddress())
                .city(request.getCity())
                .totalFloors(totalFloors)
                .totalSlots(totalSlots)
                .build();

        for(CreateFloorRequest floorRequest: request.getFloors()){
            Floor floor= Floor.builder()
                    .floorNumber(floorRequest.getFloorNumber())
                    .totalSlots(floorRequest.getSlots().size()).build();
            parkingLot.addFloor(floor);
            for(CreateParkingSlotRequest slotRequest: floorRequest.getSlots()){
                ParkingSlot slot=ParkingSlot.builder()
                        .slotNumber(slotRequest.getSlotNumber())
                        .slotSize(slotRequest.getSlotSize())
                        .pricingType(slotRequest.getPricingType())
                        .status(SlotStatus.AVAILABLE)
                        //.floor(floor) instead of creating helper methods we can do like this bidirectional mapping
                        .build();
                floor.addParkingSlot(slot);
            }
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
    public List<ParkingSlotResponse> getParkingSlots(Long parkingLotId) {

        ParkingLot parkingLot = parkingLotRepository.findById(parkingLotId)
                .orElseThrow(() -> new RuntimeException("Parking lot not found"));

        return parkingLot.getFloors().stream()
                .flatMap(floor -> floor.getParkingSlots().stream())
                .map(slot -> ParkingSlotResponse.builder()
                        .id(slot.getId())
                        .slotNumber(slot.getSlotNumber())
                        .status(slot.getStatus())
                        .pricingType(slot.getPricingType())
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

        List<ParkingLot> parkingLots = parkingLotRepository.findAll();

        return parkingLots.stream()
                .map(parkingLot -> ParkingLotResponse.builder()
                        .id(parkingLot.getId())
                        .name(parkingLot.getName())
                        .address(parkingLot.getAddress())
                        .city(parkingLot.getCity())
                        .totalSlots(parkingLot.getTotalSlots())
                        .build())
                .toList();
    }
}
