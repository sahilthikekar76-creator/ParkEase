package com.parkease.backend.notification.outbox.processor;

public interface OutboxRetryService {
    void recordFailure(Long eventId, Exception exception);
}
