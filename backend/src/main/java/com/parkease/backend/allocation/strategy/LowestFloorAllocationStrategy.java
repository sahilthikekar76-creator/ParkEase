
package com.parkease.backend.parkingSlot.strategy;

import com.parkease.backend.allocation.strategy.ParkingSlotAllocationStrategy;
import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.vehicle.enums.VehicleType;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class LowestFloorAllocationStrategy implements ParkingSlotAllocationStrategy {

    @Override
    public ParkingSlot allocate(
            List<ParkingSlot> availableSlots,
            VehicleType vehicleType
    ) {

        return availableSlots.stream()
                .filter(slot -> slot.getSlotSize().canFit(vehicleType))
                .min(
                        Comparator.comparing(
                                        (ParkingSlot slot) -> slot.getFloor().getFloorNumber()
                                )
                                .thenComparing(slot -> slot.getSlotSize())
                                .thenComparing(ParkingSlot::getSlotNumber)
                )

                .orElseThrow(() ->
                        new RuntimeException("No suitable parking slot available")
                );
    }
}
