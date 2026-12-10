package com.parkease.backend.state.booking;

import com.parkease.backend.entity.Booking;
import com.parkease.backend.entity.BookingStatus;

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