
package com.parkease.backend.parkingSlot.entity;

import com.parkease.backend.booking.entity.Booking;
import com.parkease.backend.floor.entity.Floor;
import com.parkease.backend.parkingSlot.enums.SlotSize;
import com.parkease.backend.parkingSlot.enums.SlotStatus;
import com.parkease.backend.pricing.strategy.PricingType;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parking_slots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String slotNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SlotStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "floor_id", nullable = false)
    private Floor floor;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SlotSize slotSize;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PricingType pricingType;

    @OneToMany(mappedBy = "parkingSlot")
    @Builder.Default
    private List<Booking> bookings = new ArrayList<>();
}
