package com.parkease.backend.service.impl;

import com.parkease.backend.dto.DashboardResponse;
import com.parkease.backend.entity.BookingStatus;
import com.parkease.backend.entity.SlotStatus;
import com.parkease.backend.repository.BookingRepository;
import com.parkease.backend.repository.ParkingLotRepository;
import com.parkease.backend.repository.ParkingSlotRepository;
import com.parkease.backend.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {
    private final ParkingSlotRepository parkingSlotRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final BookingRepository bookingRepository;
    @Override
    public DashboardResponse getDashboard() {
        long totalParkingLots=parkingLotRepository.count();

        long totalParkingSlots=parkingSlotRepository.count();

        long availableSlots=parkingSlotRepository.countByStatus(SlotStatus.AVAILABLE);

        long occupiedSlots=parkingSlotRepository.countByStatus(SlotStatus.OCCUPIED);

        long activeBookings=bookingRepository.countByStatus(BookingStatus.ACTIVE);

        long completedBookings=bookingRepository.countByStatus(BookingStatus.COMPLETED);

        return DashboardResponse.builder()
                .totalParkingLots(totalParkingLots)
                .totalParkingSlots(totalParkingSlots)
                .availableSlots(availableSlots)
                .occupiedSlots(occupiedSlots)
                .activeBooking(activeBookings)
                .completedBookings(completedBookings)
                .build();
    }
}
