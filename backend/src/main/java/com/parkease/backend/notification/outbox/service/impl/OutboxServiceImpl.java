package com.parkease.backend.notification.outbox.service.impl;

import com.parkease.backend.notification.outbox.entity.OutboxEvent;
import com.parkease.backend.notification.outbox.enums.OutboxEventType;
import com.parkease.backend.notification.outbox.repository.OutboxEventRepository;
import com.parkease.backend.notification.outbox.service.OutboxService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OutboxServiceImpl implements OutboxService {
    private final OutboxEventRepository outboxEventRepository;
    @Override
    @Transactional
    public void saveEvent(OutboxEventType eventType, Long aggregateId) {
        OutboxEvent event=OutboxEvent.builder()
                .eventType(eventType)
                .aggregateId(aggregateId)
                .build();

        outboxEventRepository.save(event);
    }
}
