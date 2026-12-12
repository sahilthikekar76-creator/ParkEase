package com.parkease.backend.parkinglot.repository;

import com.parkease.backend.parkinglot.entity.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParkingLotRepository  extends JpaRepository<ParkingLot,Long> {
    List<ParkingLot>findByCityIgnoreCase(String city);
}
