package com.parkease.backend.booking.state;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;

public interface BookingState {
    BookingStatus getBookingStatus();
    void complete(Booking booking);
    void cancel(Booking booking);
}
