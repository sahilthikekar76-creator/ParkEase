package com.parkease.backend.booking.service;

import com.parkease.backend.booking.dto.BookingResponse;
import com.parkease.backend.booking.dto.CreateBookingRequest;
import com.parkease.backend.payment.dto.InitiateBookingPaymentResponse;
import com.parkease.backend.payment.dto.PaymentMethod;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookingService {
    BookingResponse createBooking(CreateBookingRequest request);
    InitiateBookingPaymentResponse completeBooking(Long bookingId, PaymentMethod paymentMethod);
    BookingResponse getBookingById(Long bookingId);
    List<BookingResponse>getMyBookings();
    Page<BookingResponse> getAllBookings(Pageable pageable);
    BookingResponse getBookingByIdForAdmin(Long bookingId);
    BookingResponse cancelBooking(Long bookingId);
}
