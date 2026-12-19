package com.parkease.backend.parkingSlot.repository;

import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.parkingSlot.enums.SlotStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot,Long> {
    long countByStatus(SlotStatus status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM ParkingSlot s WHERE s.id = :id")
    Optional<ParkingSlot> findByIdForUpdate(@Param("id") Long id);


    @Query("""
    SELECT s
    FROM ParkingSlot s
    JOIN s.floor f
    WHERE f.parkingLot.id = :parkingLotId
    AND s.status = :status
""")
    List<ParkingSlot> findAvailableSlotsByParkingLot(
            @Param("parkingLotId") Long parkingLotId,
            @Param("status") SlotStatus status
    );

}
