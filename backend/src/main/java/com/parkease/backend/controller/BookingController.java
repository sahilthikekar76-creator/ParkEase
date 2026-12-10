package com.parkease.backend.controller;

import com.parkease.backend.dto.BookingResponse;
import com.parkease.backend.dto.CreateBookingRequest;
import com.parkease.backend.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;
    @PostMapping
    public BookingResponse createBooking(@RequestBody CreateBookingRequest request){
        return bookingService.createBooking(request);
    }
    @PutMapping("/{bookingId}/complete")
    public BookingResponse completeBooking(@PathVariable Long bookingId){
        return bookingService.completeBooking(bookingId);
    }
    @GetMapping("/{bookingId}")
    public BookingResponse getBookingById(@PathVariable Long bookingId){
        return bookingService.getBookingById(bookingId);
    }
    @GetMapping("/my-bookings")
    public List<BookingResponse>getMyBookings(){
        return bookingService.getMyBookings();
    }

    @PutMapping("/{bookingId}/cancel")
    public BookingResponse cancelBooking(@PathVariable Long bookingId){
        return bookingService.cancelBooking(bookingId);
    }
}
