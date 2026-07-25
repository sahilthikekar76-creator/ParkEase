package com.parkease.backend.service.impl;

import com.parkease.backend.dto.BookingResponse;
import com.parkease.backend.dto.CreateBookingRequest;
import com.parkease.backend.entity.*;
import com.parkease.backend.repository.BookingRepository;
import com.parkease.backend.repository.ParkingLotRepository;
import com.parkease.backend.repository.ParkingSlotRepository;
import com.parkease.backend.repository.UserRepository;
import com.parkease.backend.service.BookingService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public BookingResponse createBooking(CreateBookingRequest request) {
        String email= SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user=userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));

        ParkingSlot slot=parkingSlotRepository.findById(request.getParkingSlotId()).orElseThrow(()->new RuntimeException("Parking slot not found"));

        if(slot.getStatus()!= SlotStatus.AVAILABLE){
            throw new RuntimeException("Parking slot is already occupied");
        }

        Booking booking=Booking.builder()
                .user(user)
                .parkingSlot(slot)
                .vehicleNumber(request.getVehicleNumber())
                .startTime(LocalDateTime.now())
                .status(BookingStatus.ACTIVE)
                .build();
        slot.setStatus(SlotStatus.OCCUPIED);
        Booking savedbooking=bookingRepository.save(booking);

        parkingSlotRepository.save(slot);

        return BookingResponse.builder()
                .bookingId(savedbooking.getId())
                .parkingLotName(slot.getParkingLot().getName())
                .slotNumber(slot.getSlotNumber())
                .vehicleNumber(savedbooking.getVehicleNumber())
                .startTime(savedbooking.getStartTime())
                .status(savedbooking.getStatus())
                .build();
    }

    @Override
    public BookingResponse completeBooking(Long bookingId) {
        Booking booking=bookingRepository.findById(bookingId).orElseThrow(
                ()->new RuntimeException("booking not found")
        );
        if(booking.getStatus()!=BookingStatus.ACTIVE){
            throw new RuntimeException("booking is alreday completed or cancelled");
        }
        booking.setEndtime(LocalDateTime.now());
        booking.setStatus(BookingStatus.COMPLETED);

        ParkingSlot slot=booking.getParkingSlot();
        slot.setStatus(SlotStatus.AVAILABLE);

        bookingRepository.save(booking);

        return BookingResponse.builder()
                .bookingId(booking.getId())
                .parkingLotName(slot.getParkingLot().getName())
                .slotNumber(slot.getSlotNumber())
                .vehicleNumber(booking.getVehicleNumber())
                .startTime(booking.getStartTime())
                .status(booking.getStatus())
                .build();

    }
}
