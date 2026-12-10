package com.parkease.backend.repository;

import com.parkease.backend.entity.Booking;
import com.parkease.backend.entity.BookingStatus;
import com.parkease.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    Optional<Booking>findByIdAndUser(Long id, User user);
    List<Booking>findByUser(User user);
    long countByStatus(BookingStatus status);
}
