/*package com.parkease.backend.notification.listener;

import com.parkease.backend.booking.event.BookingCompletedEvent;
import com.parkease.backend.notification.entity.Notification;
import com.parkease.backend.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class BookingCompletedNotificationListener {
    private final NotificationService notificationService;
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleBookingCompleted(BookingCompletedEvent event){
        notificationService.createBookingCompletedNotification(event.bookingId());
    }
}*/
