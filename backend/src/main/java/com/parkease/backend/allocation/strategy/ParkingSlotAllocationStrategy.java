package com.parkease.backend.allocation.strategy;

import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.vehicle.enums.VehicleType;

import java.util.List;

public interface ParkingSlotAllocationStrategy {
    ParkingSlot allocate(List<ParkingSlot>avilableSlots, VehicleType type,Integer entranceFloor);
}
