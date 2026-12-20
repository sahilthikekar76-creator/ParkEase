package com.parkease.backend.notification.outbox.entity;

import com.parkease.backend.notification.outbox.enums.OutboxEventType;
import com.parkease.backend.notification.outbox.enums.OutboxStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "outbox_events")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutboxEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OutboxEventType eventType;

    @Column(nullable = false)
    private Long aggregateId;

    /*@Builder.Default
    @Column(nullable = false)
    private boolean isProcessed=false;*/



    @Builder.Default
    @Column(nullable = false,updatable=false)
    private LocalDateTime createdAt=LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private OutboxStatus status=OutboxStatus.PENDING;

    @Builder.Default
    @Column(nullable = false)
    private Integer retryCount=0;

    private LocalDateTime nextRetryAt;

    @Column(length = 1000)
    private String lastError;

    private LocalDateTime processedAt;



}
