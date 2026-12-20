package com.parkease.backend.notification.outbox.processor;

public interface OutboxProcessorService {
    void processPendingEvents();
}
