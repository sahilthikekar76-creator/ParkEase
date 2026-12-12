package com.parkease.backend.booking.state;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;

public class CompletedState implements BookingState{
    @Override
    public BookingStatus getBookingStatus() {
        return BookingStatus.COMPLETED;
    }

    @Override
    public void complete(Booking booking) {
        throw  new IllegalStateException("Booking is already Completed ");
    }

    @Override
    public void cancel(Booking booking) {
        throw new IllegalStateException("Completed booking can not be cancel");
    }
}
