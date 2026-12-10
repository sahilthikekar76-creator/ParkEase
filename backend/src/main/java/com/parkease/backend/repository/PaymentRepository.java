package com.parkease.backend.repository;

import com.parkease.backend.entity.Booking;
import com.parkease.backend.entity.Payment;
import com.parkease.backend.entity.PaymentStatus;
import com.parkease.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
    Optional<Payment>findByBooking(Booking booking);
    Optional<Payment>findByIdAndBookingUser(Long paymentId, User user);
    List<Payment>findByPaymentStatus(PaymentStatus paymentStatus);

    long countByPaymentStatus(PaymentStatus paymentStatus);
    @Query("""
           SELECT COALESCE(SUM(p.amount),0)
           FROM Payment p
           WHERE p.paymentStatus='SUCCESS'
          """)
    Double getTotalRevenue();
}
