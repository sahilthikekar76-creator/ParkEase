
package com.parkease.backend.parkinglot.entity;

import com.parkease.backend.floor.entity.Floor;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parking_lots")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkingLot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private Integer totalFloors;

    @Column(nullable = false)
    private Integer totalSlots;

    @OneToMany(
            mappedBy = "parkingLot",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<Floor> floors = new ArrayList<>();


    public void addFloor(Floor floor) {
        floors.add(floor);
        floor.setParkingLot(this);
    }

    public void removeFloor(Floor floor) {
        floors.remove(floor);
        floor.setParkingLot(null);
    }
}
