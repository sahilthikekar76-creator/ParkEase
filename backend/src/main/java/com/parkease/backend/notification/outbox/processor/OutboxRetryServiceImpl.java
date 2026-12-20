package com.parkease.backend.notification.outbox.processor;

import com.parkease.backend.exception.ResourceNotFoundException;
import com.parkease.backend.notification.outbox.entity.OutboxEvent;
import com.parkease.backend.notification.outbox.enums.OutboxStatus;
import com.parkease.backend.notification.outbox.repository.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OutboxRetryServiceImpl implements OutboxRetryService{
    private static final int MAX_RETRIES = 5;
    private static final long INITIAL_DELAY_SECONDS = 5;

    private final OutboxEventRepository outboxEventRepository;

    @Override
    @Transactional
    public void recordFailure(Long eventId, Exception exception) {

        OutboxEvent event = outboxEventRepository
                .findByIdForUpdate(eventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Outbox event not found"));

        if (event.getStatus() != OutboxStatus.PENDING) {
            return;
        }

        int retryCount = event.getRetryCount() + 1;
        event.setRetryCount(retryCount);

        String errorMessage = exception.getMessage();

        if (errorMessage == null) {
            errorMessage = exception.getClass().getSimpleName();
        }

        event.setLastError(
                errorMessage.length() > 1000
                        ? errorMessage.substring(0, 1000)
                        : errorMessage
        );

        if (retryCount >= MAX_RETRIES) {
            event.setStatus(OutboxStatus.FAILED);
            event.setNextRetryAt(null);
        } else {
            long delay = INITIAL_DELAY_SECONDS * (1L << (retryCount - 1));

            event.setNextRetryAt(
                    LocalDateTime.now().plusSeconds(delay)
            );
        }
    }


}
