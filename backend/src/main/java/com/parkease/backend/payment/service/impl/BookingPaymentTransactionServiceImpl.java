package com.parkease.backend.payment.service.impl;

import com.parkease.backend.auth.service.CurrentUserService;
import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;
import com.parkease.backend.booking.repository.BookingRepository;
import com.parkease.backend.exception.InvalidRequestException;
import com.parkease.backend.exception.ResourceNotFoundException;
import com.parkease.backend.payment.dto.BookingPaymentCommand;
import com.parkease.backend.payment.dto.PaymentMethod;
import com.parkease.backend.payment.service.BookingPaymentTransactionService;
import com.parkease.backend.pricing.service.PricingService;
import com.parkease.backend.parkingSlot.enums.SlotStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class BookingPaymentTransactionServiceImpl
        implements BookingPaymentTransactionService {

    private final BookingRepository bookingRepository;
    private final PricingService pricingService;
    private final CurrentUserService currentUserService;

    @Override
    @Transactional
    public BookingPaymentCommand preparePayment(Long bookingId, PaymentMethod paymentMethod) {

        // 1. Fetch booking with pessimistic lock.
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        // 2. Verify booking ownership.
        verifyBookingAccess(booking);

        // 3. Prepare payment only for an active booking.
        if (booking.getStatus() == BookingStatus.ACTIVE) {

            LocalDateTime endTime = LocalDateTime.now();

            Duration duration = Duration.between(
                    booking.getStartTime(),
                    endTime
            );

            BigDecimal parkingFee = BigDecimal.valueOf(
                    pricingService.calculateFee(
                            duration,
                            booking.getParkingSlot().getPricingType()
                    )
            );

            if (parkingFee.compareTo(BigDecimal.ZERO) <= 0) {
                throw new InvalidRequestException(
                        "Invalid parking fee"
                );
            }

            booking.setEndTime(endTime);
            booking.setParkingFee(parkingFee);

            // Payment is not completed yet.
            booking.setStatus(BookingStatus.PAYMENT_PENDING);

            // Vehicle has physically exited.
            booking.getParkingSlot().setStatus(SlotStatus.AVAILABLE);

            bookingRepository.save(booking);

        } else if (booking.getStatus() == BookingStatus.PAYMENT_PENDING) {

            // Reuse the existing payment details for retries.
            if (booking.getEndTime() == null ||
                    booking.getParkingFee() == null ||
                    booking.getParkingFee().compareTo(BigDecimal.ZERO) <= 0) {

                throw new InvalidRequestException(
                        "Booking payment details are invalid"
                );
            }

        } else {

            throw new InvalidRequestException(
                    "Payment cannot be initiated for booking status: "
                            + booking.getStatus()
            );
        }

        // 4. Create stable merchant order and idempotency identifiers.
        String merchantOrderId = "BOOKING_" + booking.getId();

        String idempotencyKey = "BOOKING_PAYMENT_" + booking.getId();

        // 5. Return payment preparation details.
        return BookingPaymentCommand.builder()
                .bookingId(booking.getId())
                .merchantOrderId(merchantOrderId)
                .idempotencyKey(idempotencyKey)
                .amount(booking.getParkingFee())
                .currency("INR")
                .paymentMethod(paymentMethod)
                .build();
    }

    private void verifyBookingAccess(Booking booking) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return;
        }

        var currentUser = currentUserService.getCurrentUser();

        if (!Objects.equals(
                booking.getUser().getId(),
                currentUser.getId())) {

            throw new AccessDeniedException(
                    "You are not authorized to access this booking"
            );
        }
    }
}