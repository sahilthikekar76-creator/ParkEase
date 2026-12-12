package com.parkease.backend.booking.controller;

import com.parkease.backend.booking.dto.BookingResponse;
import com.parkease.backend.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/bookings")
@RequiredArgsConstructor
public class AdminBookingController {
    private final BookingService bookingService;

    @GetMapping
    public Page<BookingResponse> getAllbookings(Pageable pageable){
        return bookingService.getAllBookings(pageable);
    }
    @GetMapping("/{bookingId}")
    public BookingResponse getBookingById(@PathVariable Long bookingId){
        return bookingService.getBookingByIdForAdmin(bookingId);
    }


}
