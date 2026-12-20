package com.parkease.backend.notification.service.impl;

import com.parkease.backend.auth.service.CurrentUserService;
import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.booking.repository.BookingRepository;
import com.parkease.backend.exception.ResourceNotFoundException;
import com.parkease.backend.exception.UserNotFoundException;
import com.parkease.backend.notification.dto.NotificationResponse;
import com.parkease.backend.notification.entity.Notification;
import com.parkease.backend.notification.enums.NotificationType;
import com.parkease.backend.notification.repository.NotificationRepository;
import com.parkease.backend.notification.service.NotificationService;
import com.parkease.backend.user.entity.User;
import com.parkease.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final BookingRepository bookingRepository;
    private final CurrentUserService currentUserService;
    @Override
    @Transactional
    public void createBookingCompletedNotification(
            Long bookingId,
            Long outboxEventId) {

        if (notificationRepository.existsByOutboxEventId(outboxEventId)) {
            return;
        }

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        Notification notification = Notification.builder()
                .title("Booking Completed")
                .message("Your parking session has been completed successfully.")
                .type(NotificationType.BOOKING_COMPLETED)
                .user(booking.getUser())
                .booking(booking)
                .outboxEventId(outboxEventId)
                .build();

        notificationRepository.save(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getMyNotifications() {
        User user=currentUserService.getCurrentUser();
        System.out.println(user);
        List<Notification> notifications =
                notificationRepository.findByUserIdOrderByCreatedAtDesc(user.getId());

        return notifications.stream()
                .map(notification -> NotificationResponse.builder()
                        .id(notification.getId())
                        .title(notification.getTitle())
                        .message(notification.getMessage())
                        .type(notification.getType())
                        .isRead(notification.isRead())
                        .createdAt(notification.getCreatedAt())
                        .bookingId(
                                notification.getBooking() != null
                                        ? notification.getBooking().getId()
                                        : null
                        )
                        .build())
                .toList();
    }
    @Override
    @Transactional
    public void markAsRead(Long notificationId) {

        User user = currentUserService.getCurrentUser();

        Notification notification = notificationRepository
                .findByIdAndUserId(notificationId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Notification not found")
                );

        notification.setRead(true);
    }

    @Override
    @Transactional(readOnly = true)
    public long getUnreadNotificationCount() {

        User user = currentUserService.getCurrentUser();

        return notificationRepository.countByUserIdAndIsReadFalse(
                user.getId()
        );
    }
    @Override
    @Transactional
    public void markAllAsRead() {

        User user = currentUserService.getCurrentUser();

        List<Notification> notifications =
                notificationRepository.findByUserIdAndIsReadFalse(
                        user.getId()
                );

        notifications.forEach(notification ->
                notification.setRead(true)
        );
    }
    @Override
    @Transactional
    public void createBookingCancelledNotification(
            Long bookingId,
            Long outboxEventId) {

        if (notificationRepository.existsByOutboxEventId(outboxEventId)) {
            return;
        }

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        Notification notification = Notification.builder()
                .title("Booking Cancelled")
                .message("Your parking booking has been cancelled.")
                .type(NotificationType.BOOKING_CANCELLED)
                .user(booking.getUser())
                .booking(booking)
                .outboxEventId(outboxEventId)
                .build();

        notificationRepository.save(notification);
    }
}
