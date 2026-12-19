package com.parkease.backend.notification.service;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.notification.dto.NotificationResponse;

import java.util.List;

public interface NotificationService {
    void createBookingCompletedNotification(Long bookingId);
    void createBookingCancelledNotification(Long bookingId);
    List<NotificationResponse> getMyNotifications();
    void markAsRead(Long notificationId);
    long getUnreadNotificationCount();
    void markAllAsRead();
}
