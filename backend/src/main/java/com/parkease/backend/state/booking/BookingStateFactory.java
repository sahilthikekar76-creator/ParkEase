package com.parkease.backend.state.booking;

import com.parkease.backend.entity.BookingStatus;

public class BookingStateFactory {
    public static BookingState getBookingState(BookingStatus bookingStatus){
        return switch(bookingStatus){
            case ACTIVE -> new ActiveState();
            case COMPLETED -> new CompletedState();
            case CANCELLED -> new CancelledState();
        };
    }
}
