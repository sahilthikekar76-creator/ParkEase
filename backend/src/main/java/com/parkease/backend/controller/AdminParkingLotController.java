package com.parkease.backend.controller;

import com.parkease.backend.dto.CreateParkingLotRequest;
import com.parkease.backend.dto.ParkingLotResponse;
import com.parkease.backend.dto.ParkingSlotResponse;
import com.parkease.backend.service.ParkingLotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/parking-lots")
@RequiredArgsConstructor
public class AdminParkingLotController {
    private final ParkingLotService parkingLotService;

    @PostMapping
    public ParkingLotResponse createParkingLot(@Valid @RequestBody CreateParkingLotRequest request){
        return parkingLotService.createParkingLot(request);
    }
    @GetMapping("/{parkingLotId}/slots")
    public List<ParkingSlotResponse>getParkingSlots(@PathVariable Long parkingLotId){
        return parkingLotService.getParkingSlots(parkingLotId);
    }
    @GetMapping
    public List<ParkingLotResponse>getParkingLots(@RequestParam(required = false) String city){
        if(city!=null){
            return parkingLotService.getParkingLotsByCity(city);
        }
        return parkingLotService.getAllParkingLots();
    }
}
