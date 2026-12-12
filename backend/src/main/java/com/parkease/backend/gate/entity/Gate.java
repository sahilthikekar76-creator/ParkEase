package com.parkease.backend.gate.entity;

import com.parkease.backend.gate.enums.GateType;
import com.parkease.backend.parkinglot.entity.ParkingLot;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "gates",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"parking_lot_id", "gate_type"}
                ),
                @UniqueConstraint(
                        columnNames = {"parking_lot_id", "gate_number"}
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Gate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String gateNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GateType gateType;

    @Column(nullable = false)
    private Integer floorNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_lot_id", nullable = false)
    private ParkingLot parkingLot;
}