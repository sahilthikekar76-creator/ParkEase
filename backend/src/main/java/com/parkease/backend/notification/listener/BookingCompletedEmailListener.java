package com.parkease.backend.notification.listener;

import com.parkease.backend.booking.event.BookingCompletedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class BookingCompletedEmailListener {
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleBookingCompleted(BookingCompletedEvent event) {

        System.out.println(
                "Email: Your booking has been completed. Booking ID: "
                        + event.bookingId()
        );
    }
}
