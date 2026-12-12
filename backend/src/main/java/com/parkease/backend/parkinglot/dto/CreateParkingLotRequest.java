
package com.parkease.backend.parkinglot.dto;

import com.parkease.backend.floor.dto.CreateFloorRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateParkingLotRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String address;

    @NotBlank
    private String city;

    @NotEmpty
    @Valid
    private List<CreateFloorRequest> floors;
}
