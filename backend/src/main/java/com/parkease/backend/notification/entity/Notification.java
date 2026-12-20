package com.parkease.backend.notification.entity;


import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.notification.enums.NotificationType;
import com.parkease.backend.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name="notifications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 500)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;

    @Builder.Default
    @Column(nullable = false)
    private boolean isRead = false;

    @Builder.Default
    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch =FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    //notification is not tied to only  booking it may be of payment so we keep it optional
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="booking_id")
    private Booking booking;

    @Column(name = "outbox_event_id", unique = true)
    private Long outboxEventId;
}
