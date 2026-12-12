package com.parkease.backend.parkinglot.controller;

import com.parkease.backend.parkingSlot.dto.ParkingSlotResponse;
import com.parkease.backend.parkinglot.service.ParkingLotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/parking-lots")
@RequiredArgsConstructor
public class ParkingLotController {
    private final ParkingLotService parkingLotService;

    @GetMapping("/{parkingLotId}/slots")
    public List<ParkingSlotResponse> getParkingSlots(@PathVariable Long parkingLotId){
        return parkingLotService.getParkingSlots(parkingLotId);
    }

}
