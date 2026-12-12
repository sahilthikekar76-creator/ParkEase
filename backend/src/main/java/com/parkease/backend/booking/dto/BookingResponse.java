package com.parkease.backend.booking.dto;

import com.parkease.backend.booking.entity.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long bookingId;

    private String parkingLotName;

    private String slotNumber;

    private String vehicleNumber;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private BookingStatus status;

    private Double parkingFee;
}
