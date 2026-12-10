package com.parkease.backend.exception;

public class BookingCannotBeCancelledException  extends RuntimeException{
    public BookingCannotBeCancelledException(String message){
        super(message);
    }
}
