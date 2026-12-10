package com.parkease.backend.controller;

import com.parkease.backend.dto.ParkingLotResponse;
import com.parkease.backend.dto.ParkingSlotResponse;
import com.parkease.backend.service.ParkingLotService;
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
