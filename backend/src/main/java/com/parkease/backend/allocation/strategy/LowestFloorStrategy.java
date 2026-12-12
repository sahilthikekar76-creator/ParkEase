package com.parkease.backend.allocation.strategy;

import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.vehicle.enums.VehicleType;

import java.util.Comparator;
import java.util.List;

public class LowestFloorStrategy implements ParkingSlotAllocationStrategy{
    @Override
    public ParkingSlot allocate(List<ParkingSlot> avilableSlots, VehicleType type, Integer entranceFloor) {
        return avilableSlots.stream()
                .filter(slot->slot.getSlotSize().canFit(type))
                .min(Comparator.comparing((ParkingSlot slot)->slot.getFloor().getFloorNumber())
                        .thenComparing(ParkingSlot::getSlotNumber))
                .orElse(null);
    }
}
