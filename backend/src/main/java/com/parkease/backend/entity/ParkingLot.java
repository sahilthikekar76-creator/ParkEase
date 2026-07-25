package com.parkease.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="parking_lots")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkingLot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private Integer totalSlots;

    @OneToMany(mappedBy ="parkingLot",
    cascade=CascadeType.ALL,
    orphanRemoval = true)
    @Builder.Default
    private List<ParkingSlot>parkingSlots=new ArrayList<>();

}
