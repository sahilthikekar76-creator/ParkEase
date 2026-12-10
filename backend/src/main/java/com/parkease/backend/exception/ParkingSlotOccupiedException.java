package com.parkease.backend.exception;

public class ParkingSlotOccupiedException extends RuntimeException{
    public ParkingSlotOccupiedException(String msg){
        super(msg);
    }
}
