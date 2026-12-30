
package com.parkease.backend.booking.state;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.entity.BookingStatus;
import com.parkease.backend.exception.InvalidRequestException;

public class PaymentPendingState implements BookingState {

    @Override
    public BookingStatus getBookingStatus() {
        return BookingStatus.PAYMENT_PENDING;
    }

    @Override
    public void complete(Booking booking) {
        booking.setStatus(BookingStatus.COMPLETED);
    }

    @Override
    public void cancel(Booking booking) {
        throw new InvalidRequestException(
                "Booking cannot be cancelled while payment is pending"
        );
    }
}
