
package com.parkease.backend.payment.repository;

import com.parkease.backend.payment.entity.BookingPayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingPaymentRepository
        extends JpaRepository<BookingPayment, Long> {

    Optional<BookingPayment> findByGatewayOrderId(String gatewayOrderId);

    List<BookingPayment> findByBookingId(Long bookingId);

    boolean existsByMerchantOrderId(String merchantOrderId);

}

