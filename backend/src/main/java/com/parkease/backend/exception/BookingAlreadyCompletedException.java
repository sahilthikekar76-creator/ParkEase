package com.parkease.backend.exception;

public class BookingAlreadyCompletedException extends RuntimeException{
    public BookingAlreadyCompletedException(String msg){
        super(msg);
    }
}
