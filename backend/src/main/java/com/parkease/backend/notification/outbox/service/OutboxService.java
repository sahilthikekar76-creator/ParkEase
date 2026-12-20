package com.parkease.backend.notification.outbox.service;


import com.parkease.backend.notification.outbox.enums.OutboxEventType;

public interface OutboxService {
    void saveEvent(OutboxEventType eventType,Long aggregateId);
}
