
package com.parkease.backend.floor.entity;

import com.parkease.backend.parkingSlot.entity.ParkingSlot;
import com.parkease.backend.parkinglot.entity.ParkingLot;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "floors",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"parking_lot_id", "floor_number"}
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Floor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "floor_number", nullable = false)
    private Integer floorNumber;

    @Column(nullable = false)
    private Integer totalSlots;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_lot_id", nullable = false)
    private ParkingLot parkingLot;

    @OneToMany(
            mappedBy = "floor",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<ParkingSlot> parkingSlots = new ArrayList<>();

    public void addParkingSlot(ParkingSlot slot) {
        parkingSlots.add(slot);
        slot.setFloor(this);
    }

    public void removeParkingSlot(ParkingSlot slot) {
        parkingSlots.remove(slot);
        slot.setFloor(null);
    }
}

