package com.parkease.backend.allocation.strategy;

import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.vehicle.enums.VehicleType;

import java.util.Comparator;
import java.util.List;

public class NearestFloorStrategy implements ParkingSlotAllocationStrategy{

    @Override
    public ParkingSlot allocate(List<ParkingSlot> availableSlots, VehicleType type) {
        return availableSlots.stream()
                .filter(slot->slot.getSlotSize().canFit(type))
                //  Find the nearest floor
                .min(Comparator.comparing(
                        (ParkingSlot slot)->Math.abs(slot.getFloor().getFloorNumber()))
                        // Tie-breaker: lower floor first
                        .thenComparing(slot->slot.getFloor().getFloorNumber())
                        // Tie-breaker: lower slot number
                        .thenComparing(ParkingSlot::getSlotNumber)
                )
                .orElse(null);
    }
}
