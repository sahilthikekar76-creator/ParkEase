package com.parkease.backend.booking.state;

import com.parkease.backend.booking.entity.BookingStatus;

public class BookingStateFactory {
    public static BookingState getBookingState(BookingStatus bookingStatus){
        return switch(bookingStatus){
            case ACTIVE -> new ActiveState();
            case COMPLETED -> new CompletedState();
            case CANCELLED -> new CancelledState();
            case PAYMENT_PENDING -> new PaymentPendingState();
        };
    }
}
