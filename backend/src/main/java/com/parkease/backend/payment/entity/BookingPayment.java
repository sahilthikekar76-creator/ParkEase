package com.parkease.backend.payment.entity;


import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.payment.enums.BookingPaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "booking_payments")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookingPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(nullable = false, unique = true)
    private String gatewayOrderId;

    @Column(nullable = false)
    private String merchantOrderId;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingPaymentStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}

