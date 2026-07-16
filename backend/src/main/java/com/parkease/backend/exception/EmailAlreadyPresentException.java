package com.parkease.backend.exception;

public class EmailAlreadyPresentException extends RuntimeException{
    public EmailAlreadyPresentException(String msg){
        super(msg);
    }
}
