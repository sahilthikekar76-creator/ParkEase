
package com.parkease.backend.booking.service.impl;

import com.parkease.backend.auth.service.CurrentUserService;
import com.parkease.backend.booking.dto.BookingResponse;
import com.parkease.backend.booking.dto.CreateBookingRequest;
import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;
import com.parkease.backend.booking.repository.BookingRepository;
import com.parkease.backend.booking.service.BookingService;
import com.parkease.backend.booking.state.BookingState;
import com.parkease.backend.booking.state.BookingStateFactory;
import com.parkease.backend.exception.*;
import com.parkease.backend.gate.entity.Gate;
import com.parkease.backend.gate.enums.GateType;
import com.parkease.backend.gate.repository.GateRepository;
import com.parkease.backend.notification.outbox.enums.OutboxEventType;
import com.parkease.backend.notification.outbox.service.OutboxService;
import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.parkingSlot.enums.SlotStatus;
import com.parkease.backend.parkingSlot.service.impl.SlotAllocationService;
import com.parkease.backend.payment.dto.InitiateBookingPaymentResponse;
import com.parkease.backend.payment.dto.PaymentMethod;
import com.parkease.backend.payment.service.BookingPaymentService;
import com.parkease.backend.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final GateRepository gateRepository;
    private final SlotAllocationService slotAllocationService;
    private final OutboxService outboxService;
    private final CurrentUserService currentUserService;
    private final BookingPaymentService bookingPaymentService;

    private BookingResponse mapToBookingResponse(Booking booking) {
        return BookingResponse.builder()
                .bookingId(booking.getId())
                .parkingLotName(booking.getParkingSlot().getFloor()
                        .getParkingLot().getName())
                .floorNumber(booking.getParkingSlot().getFloor()
                        .getFloorNumber())
                .slotNumber(booking.getParkingSlot().getSlotNumber())
                .vehicleNumber(booking.getVehicleNumber())
                .startTime(booking.getStartTime())
                .endTime(booking.getEndTime())
                .status(booking.getStatus())
                .parkingFee(booking.getParkingFee())
                .build();
    }

    private boolean isAdmin() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));
    }

    private void verifyBookingAccess(Booking booking) {

        if (isAdmin()) {
            return;
        }

        User currentUser = currentUserService.getCurrentUser();

        if (!Objects.equals(
                booking.getUser().getId(),
                currentUser.getId())) {

            throw new AccessDeniedException(
                    "You are not authorized to access this booking");
        }
    }

    @Override
    @Transactional
    public BookingResponse createBooking(CreateBookingRequest request) {

        User user = currentUserService.getCurrentUser();

        Gate entryGate = gateRepository.findById(request.getEntryGateId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Entry gate not found"));

        if (entryGate.getGateType() != GateType.ENTRY) {
            throw new InvalidRequestException(
                    "Invalid gate: Expected an entry gate");
        }

        ParkingSlot selectedSlot = slotAllocationService.allocate(
                entryGate.getParkingLot().getId(),
                request.getVehicleType()
        );

        Booking booking = Booking.builder()
                .user(user)
                .parkingSlot(selectedSlot)
                .vehicleNumber(request.getVehicleNumber())
                .startTime(LocalDateTime.now())
                .status(BookingStatus.ACTIVE)
                .build();

        selectedSlot.setStatus(SlotStatus.OCCUPIED);

        Booking savedBooking = bookingRepository.save(booking);

        return mapToBookingResponse(savedBooking);
    }

    // Payment preparation and gateway communication are handled
    // by BookingPaymentServiceImpl.
    @Override
    public InitiateBookingPaymentResponse completeBooking(Long bookingId, PaymentMethod paymentMethod) {
        return bookingPaymentService.initiatePayment(bookingId,paymentMethod);
    }

    @Override
    public BookingResponse getBookingById(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        verifyBookingAccess(booking);

        return mapToBookingResponse(booking);
    }

    @Override
    public List<BookingResponse> getMyBookings() {

        User user = currentUserService.getCurrentUser();

        List<Booking> bookings = bookingRepository.findByUser(user);

        return bookings.stream()
                .map(this::mapToBookingResponse)
                .toList();
    }

    @Override
    public Page<BookingResponse> getAllBookings(Pageable pageable) {

        Page<Booking> bookings = bookingRepository.findAll(pageable);

        return bookings.map(this::mapToBookingResponse);
    }

    @Override
    public BookingResponse getBookingByIdForAdmin(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        return mapToBookingResponse(booking);
    }

    @Override
    @Transactional
    public BookingResponse cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking Not Found"));

        verifyBookingAccess(booking);

        BookingState state =
                BookingStateFactory.getBookingState(booking.getStatus());

        state.cancel(booking);

        ParkingSlot slot = booking.getParkingSlot();
        slot.setStatus(SlotStatus.AVAILABLE);

        bookingRepository.save(booking);

        outboxService.saveEvent(
                OutboxEventType.BOOKING_CANCELLED,
                booking.getId()
        );

        return mapToBookingResponse(booking);
    }
}
