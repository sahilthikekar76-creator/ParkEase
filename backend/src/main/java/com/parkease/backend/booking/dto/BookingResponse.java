package com.parkease.backend.booking.dto;

import com.parkease.backend.booking.entity.BookingStatus;
import com.parkease.backend.floor.entity.Floor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long bookingId;

    private String parkingLotName;

    private Integer floorNumber;

    private String slotNumber;

    private String vehicleNumber;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private BookingStatus status;

    private BigDecimal parkingFee;
}
