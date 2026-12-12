
package com.parkease.backend.floor.dto;

import com.parkease.backend.parkingSlot.dto.CreateParkingSlotRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateFloorRequest {

    @NotNull
    @Min(0)
    private Integer floorNumber;

    @NotEmpty
    @Valid
    private List<CreateParkingSlotRequest> slots;
}
