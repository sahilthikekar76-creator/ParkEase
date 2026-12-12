package com.parkease.backend.parkingSlot.enums;

import com.parkease.backend.vehicle.enums.VehicleType;

public enum SlotSize {
    SMALL,
    MEDIUM,
    LARGE;

    public boolean canFit(VehicleType vehicleType) {

        return switch (this) {
            case SMALL -> vehicleType == VehicleType.BIKE;

            case MEDIUM ->
                    vehicleType == VehicleType.BIKE ||
                            vehicleType == VehicleType.CAR;

            case LARGE -> true;
        };
    }

}
