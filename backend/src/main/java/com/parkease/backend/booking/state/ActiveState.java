package com.parkease.backend.booking.state;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;

public class ActiveState implements BookingState{
    @Override
    public BookingStatus getBookingStatus() {
        return BookingStatus.ACTIVE;
    }

    @Override
    public void complete(Booking booking) {
        booking.setStatus(BookingStatus.COMPLETED);
    }

    @Override
    public void cancel(Booking booking) {
        booking.setStatus(BookingStatus.CANCELLED);
    }
}
