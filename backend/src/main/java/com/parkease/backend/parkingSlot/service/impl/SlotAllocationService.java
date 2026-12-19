
package com.parkease.backend.parkingSlot.service.impl;

import com.parkease.backend.allocation.strategy.ParkingSlotAllocationStrategy;
import com.parkease.backend.exception.ResourceNotFoundException;
import com.parkease.backend.exception.SlotUnavilableException;
import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.parkingSlot.enums.SlotStatus;
import com.parkease.backend.parkingSlot.repository.ParkingSlotRepository;
import com.parkease.backend.vehicle.enums.VehicleType;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SlotAllocationService {

    private final ParkingSlotRepository parkingSlotRepository;
    private final ParkingSlotAllocationStrategy allocationStrategy;
    private final EntityManager entityManager;

    @Transactional
    public ParkingSlot allocate(Long parkingLotId, VehicleType vehicleType) {

        List<ParkingSlot> availableSlots =
                parkingSlotRepository.findAvailableSlotsByParkingLot(
                        parkingLotId,
                        SlotStatus.AVAILABLE
                );

        while (!availableSlots.isEmpty()) {

            ParkingSlot selectedSlot =
                    allocationStrategy.allocate( availableSlots,vehicleType);

            ParkingSlot lockedSlot =
                    parkingSlotRepository.findByIdForUpdate(selectedSlot.getId())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException("Parking slot not found"));

            if (lockedSlot.getStatus() == SlotStatus.AVAILABLE
                    && lockedSlot.getSlotSize().canFit(vehicleType)) {

                return lockedSlot;
            }

            availableSlots.removeIf(
                    slot -> slot.getId().equals(selectedSlot.getId())
            );
        }


           throw  new SlotUnavilableException("No suitable parking slot available");
    }

}
