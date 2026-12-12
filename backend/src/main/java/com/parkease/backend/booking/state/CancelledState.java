package com.parkease.backend.booking.state;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;

public class CancelledState implements BookingState {

    @Override
    public BookingStatus getBookingStatus() {
        return BookingStatus.CANCELLED;
    }

    @Override
    public void complete(Booking booking) {
        throw new IllegalStateException(
                "Cannot complete a cancelled booking"
        );
    }

    @Override
    public void cancel(Booking booking) {
        throw new IllegalStateException(
                "Booking is already cancelled"
        );
    }
}