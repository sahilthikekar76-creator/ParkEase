package com.parkease.backend.notification.outbox.processor;

import com.parkease.backend.notification.outbox.entity.OutboxEvent;
import com.parkease.backend.notification.outbox.enums.OutboxStatus;
import com.parkease.backend.notification.outbox.repository.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OutboxProcessorServiceImpl  implements OutboxProcessorService{
    private final OutboxEventRepository outboxEventRepository;
    private final OutboxEventHandler outboxEventHandler;
    private final OutboxRetryService outboxRetryService;

    @Override
    @Scheduled(fixedDelay = 5000)
    public void processPendingEvents() {
        //List<OutboxEvent>pendingEvents=outboxEventRepository.findByisProcessedFalseOrderByCreatedAtAsc();
        List<OutboxEvent>pendingEvents=outboxEventRepository
                .findReadyEvents(OutboxStatus.PENDING, LocalDateTime.now());

        for(OutboxEvent event:pendingEvents){
            try{
                outboxEventHandler.processEvent(event.getId());
            } catch (Exception e) {
                log.error("FAiled to process outbox event with ID:{}",event.getId(),e);
                outboxRetryService.recordFailure(event.getId(), e);
            }
        }
    }
}
