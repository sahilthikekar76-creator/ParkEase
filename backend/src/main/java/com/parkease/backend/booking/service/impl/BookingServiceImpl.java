package com.parkease.backend.booking.service.impl;

import com.parkease.backend.user.entity.User;
import com.parkease.backend.booking.dto.BookingResponse;
import com.parkease.backend.booking.dto.CreateBookingRequest;
import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;
import com.parkease.backend.exception.*;
import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.parkingSlot.enums.SlotStatus;
import com.parkease.backend.booking.repository.BookingRepository;
import com.parkease.backend.parkingSlot.repository.ParkingSlotRepository;
import com.parkease.backend.user.repository.UserRepository;
import com.parkease.backend.booking.service.BookingService;
import com.parkease.backend.pricing.service.PricingService;
import com.parkease.backend.booking.state.BookingState;
import com.parkease.backend.booking.state.BookingStateFactory;
import com.parkease.backend.pricing.strategy.PricingType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final UserRepository userRepository;
    private final PricingService pricingService;

    private BookingResponse mapToBookingResponse(Booking booking){
        return BookingResponse.builder()
                                .bookingId(booking.getId())
                                .parkingLotName(booking.getParkingSlot().getParkingLot().getName())
                                .slotNumber(booking.getParkingSlot().getSlotNumber())
                                .vehicleNumber(booking.getVehicleNumber())
                                .startTime(booking.getStartTime())
                                .endTime(booking.getEndTime())
                                .status(booking.getStatus())
                .parkingFee(booking.getParkingFee())
                .build();
    }
    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email).orElseThrow(()->new UserNotFoundException("User not found"));

    }

    private boolean isAdmin() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));
    }

    private void verifyBookingAccess(Booking booking) {

        // Admin can manage every booking
        if (isAdmin()) {
            return;
        }

        // Regular user can manage only their own booking
        User currentUser = getCurrentUser();

        if (booking.getUser().getId() != currentUser.getId()) {
            throw new AccessDeniedException(
                    "You are not authorized to access this booking"
            );
        }
    }

    @Override
    @Transactional
    public BookingResponse createBooking(CreateBookingRequest request) {
        User user=getCurrentUser();

        ParkingSlot slot=parkingSlotRepository.findByIdForUpdate(request.getParkingSlotId()).orElseThrow(()->new RuntimeException("Parking slot not found"));

        if(slot.getStatus()!= SlotStatus.AVAILABLE){
            throw new ParkingSlotOccupiedException("Parking slot is already occupied");
        }

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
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

        return mapToBookingResponse(savedbooking);
    }

    @Override
    @Transactional
    public BookingResponse completeBooking(Long bookingId) {
        Booking booking=bookingRepository.findById(bookingId).orElseThrow(
                ()->new BookingNotFoundException("booking not found")
        );
        verifyBookingAccess(booking);

        BookingState bookingState= BookingStateFactory.getBookingState(booking.getStatus());

        booking.setEndTime(LocalDateTime.now());
        Duration duration=Duration.between(
                booking.getStartTime(),
                booking.getEndTime()
        );
        PricingType type=booking.getParkingSlot().getPricingType();
        double parkingFees=pricingService.calculateFee(duration, type);
        booking.setParkingFee(parkingFees);
        bookingState.complete(booking);

        ParkingSlot slot=booking.getParkingSlot();
        slot.setStatus(SlotStatus.AVAILABLE);

        Booking savedbooking=bookingRepository.save(booking);
        return mapToBookingResponse(savedbooking);
    }

    @Override
    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new BookingNotFoundException("Booking not found"));

        verifyBookingAccess(booking);

        return mapToBookingResponse(booking);
    }

    @Override
    public List<BookingResponse> getMyBookings() {
       User user=getCurrentUser();
        List<Booking>bookings=bookingRepository.findByUser(user);
        return bookings.stream()
                .map(this::mapToBookingResponse).toList();
    }

    @Override
    public Page<BookingResponse> getAllBookings(Pageable pageable) {
        Page<Booking>bookings=bookingRepository.findAll(pageable);
        return bookings.map(this::mapToBookingResponse);

    }

    @Override
    public BookingResponse getBookingByIdForAdmin(Long bookingId) {
        Booking booking=bookingRepository.findById(bookingId).orElseThrow(
                ()->new BookingNotFoundException("Booking not found")
        );
        return mapToBookingResponse(booking);
    }

    @Override
    @Transactional
    public BookingResponse cancelBooking(Long bookingId) {

        /*Booking booking=bookingRepository.findByIdAndUser(bookingId,user).orElseThrow(
                ()->new BookingNotFoundException("Booking Not Found")
        );*/
        Booking booking=bookingRepository.findById(bookingId).orElseThrow(
                ()->new BookingNotFoundException("Booking Not Found")
        );
        verifyBookingAccess(booking);

        BookingState state = BookingStateFactory.getBookingState(booking.getStatus());
        state.cancel(booking);

        ParkingSlot slot=booking.getParkingSlot();
        slot.setStatus(SlotStatus.AVAILABLE);

        bookingRepository.save(booking);
        return mapToBookingResponse(booking);
    }
}


