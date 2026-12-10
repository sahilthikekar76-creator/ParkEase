package com.parkease.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {
    private Long totalParkingLots;
    private Long totalParkingSlots;
    private Long availableSlots;
    private Long occupiedSlots;
    private Long activeBooking;
    private Long completedBookings;
}
