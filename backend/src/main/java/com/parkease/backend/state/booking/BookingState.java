package com.parkease.backend.state.booking;

import com.parkease.backend.entity.Booking;
import com.parkease.backend.entity.BookingStatus;

public interface BookingState {
    BookingStatus getBookingStatus();
    void complete(Booking booking);
    void cancel(Booking booking);
}
