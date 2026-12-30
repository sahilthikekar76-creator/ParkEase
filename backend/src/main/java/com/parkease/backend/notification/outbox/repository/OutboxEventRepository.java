package com.parkease.backend.notification.outbox.repository;

import com.parkease.backend.notification.outbox.entity.OutboxEvent;
import com.parkease.backend.notification.outbox.enums.OutboxStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent,Long> {
    //List<OutboxEvent>findByisProcessedFalseOrderByCreatedAtAsc();
    @Query("""
            SELECT e FROM OutboxEvent e 
            WHERE e.status=:status
            AND(
            e.nextRetryAt IS NULL 
            OR e.nextRetryAt<=:currentTime
            )
            ORDER BY e.createdAt ASC
            """)
    List<OutboxEvent>findReadyEvents(
            @Param("status")OutboxStatus status,
            @Param("currentTime")LocalDateTime currentTime
            );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT e FROM OutboxEvent e WHERE e.id=:id")
    Optional<OutboxEvent>findByIdForUpdate(@Param("id")Long id);

    @Query(value = """
        SELECT *
        FROM outbox_events
        WHERE status = 'PENDING'
        AND (
            next_retry_at IS NULL
            OR next_retry_at <= :currentTime
        )
        ORDER BY created_at ASC
        LIMIT 1
        FOR UPDATE SKIP LOCKED
        """, nativeQuery = true)
    Optional<OutboxEvent> findNextReadyEventForUpdate(
            @Param("currentTime") LocalDateTime currentTime
    );
}
