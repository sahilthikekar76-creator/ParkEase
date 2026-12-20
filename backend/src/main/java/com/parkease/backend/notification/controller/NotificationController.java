package com.parkease.backend.notification.controller;

import com.parkease.backend.notification.dto.NotificationResponse;
import com.parkease.backend.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @GetMapping
    public List<NotificationResponse>getMyNotification(){
        return notificationService.getMyNotifications();
    }

    @PutMapping("/{notificationId}/read")
    public ResponseEntity<Void> markAsRead(
            @PathVariable Long notificationId) {

        notificationService.markAsRead(notificationId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/unread-count")
    public ResponseEntity<Long> getUnreadNotificationCount() {
        return ResponseEntity.ok(
                notificationService.getUnreadNotificationCount()
        );
    }

    @PutMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead() {

        notificationService.markAllAsRead();

        return ResponseEntity.noContent().build();
    }
    @PostMapping("/test-idempotency")
    public void testIdempotency(
            @RequestParam Long bookingId,
            @RequestParam Long outboxEventId) {

        notificationService.createBookingCancelledNotification(
                bookingId,
                outboxEventId
        );
    }
}
