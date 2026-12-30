package com.parkease.backend.notification.outbox.processor;

import com.parkease.backend.exception.ResourceNotFoundException;
import com.parkease.backend.notification.outbox.entity.OutboxEvent;
import com.parkease.backend.notification.outbox.enums.OutboxStatus;
import com.parkease.backend.notification.outbox.repository.OutboxEventRepository;
import com.parkease.backend.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OutboxEventHandler {

    private final OutboxEventRepository outboxEventRepository;
    private final NotificationService notificationService;

    @Transactional
    public void processEvent(Long eventId) {

        OutboxEvent event = outboxEventRepository
                .findByIdForUpdate(eventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Outbox event not found"));

        if (event.getStatus() != OutboxStatus.PENDING) {
            return;
        }

        switch (event.getEventType()) {
            case BOOKING_COMPLETED -> notificationService.createBookingCompletedNotification(
                    event.getAggregateId(),
                    event.getId()
            );

            case BOOKING_CANCELLED -> notificationService.createBookingCancelledNotification(
                    event.getAggregateId(),
                    event.getId()
            );
        }

        event.setStatus(OutboxStatus.PROCESSED);
        event.setProcessedAt(LocalDateTime.now());
        event.setLastError(null);
        event.setNextRetryAt(null);
    }
    @Transactional
    public boolean processNextEvent() {

        Optional<OutboxEvent> optionalEvent =
                outboxEventRepository.findNextReadyEventForUpdate(
                        LocalDateTime.now()
                );

        if (optionalEvent.isEmpty()) {
            return false;
        }

        OutboxEvent event = optionalEvent.get();

        switch (event.getEventType()) {
            case BOOKING_COMPLETED ->
                    notificationService.createBookingCompletedNotification(
                            event.getAggregateId(),
                            event.getId()
                    );

            case BOOKING_CANCELLED ->
                    notificationService.createBookingCancelledNotification(
                            event.getAggregateId(),
                            event.getId()
                    );
        }

        event.setStatus(OutboxStatus.PROCESSED);
        event.setProcessedAt(LocalDateTime.now());
        event.setLastError(null);
        event.setNextRetryAt(null);

        return true;
    }
}
