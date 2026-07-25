package com.parkease.backend.repository;

import com.parkease.backend.entity.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot,Long> {
}
