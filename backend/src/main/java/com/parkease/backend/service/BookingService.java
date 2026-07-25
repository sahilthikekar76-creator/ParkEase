package com.parkease.backend.service;

import com.parkease.backend.dto.BookingResponse;
import com.parkease.backend.dto.CreateBookingRequest;

public interface BookingService {
    BookingResponse createBooking(CreateBookingRequest request);
    BookingResponse completeBooking(Long bookingId);
}
