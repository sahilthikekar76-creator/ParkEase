package com.parkease.backend.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<ErrorResponse>buildErrorResponse(HttpStatus status,String message,String path){
        ErrorResponse errorResponse=ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .path(path)
                .build();
        return new ResponseEntity<>(errorResponse,status);
    }
    @ExceptionHandler(EmailAlreadyPresentException.class)
    public ResponseEntity<ErrorResponse>handleEmailAlreadyPresentException(EmailAlreadyPresentException ex, HttpServletRequest request){
        return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage(),request.getRequestURI());
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse>handleUserNotFoundException(UserNotFoundException ex,HttpServletRequest request){
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(),request.getRequestURI());
    }
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse>handleInvalidCredentialsException(InvalidCredentialsException ex,HttpServletRequest request){
        return buildErrorResponse(HttpStatus.UNAUTHORIZED, ex.getMessage(),request.getRequestURI());

    }
    @ExceptionHandler(BookingAlreadyCompletedException.class)
    public ResponseEntity<ErrorResponse>handleBookingAlreadyCompletedException(
            BookingAlreadyCompletedException ex,HttpServletRequest request
    ){
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(),request.getRequestURI());
    }
    @ExceptionHandler(ParkingSlotOccupiedException.class)
    public ResponseEntity<ErrorResponse>handleParkingSlotOccupiedException(
            ParkingSlotOccupiedException ex,HttpServletRequest request
    ){
        return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage(),request.getRequestURI());
    }

    @ExceptionHandler(BookingCannotBeCancelledException.class)
    public ResponseEntity<ErrorResponse>handleBookingCannotBeCancelledException(
            BookingCannotBeCancelledException ex,HttpServletRequest request
    ){
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request.getRequestURI());
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse>handleResourceNotFoundException(
            ResourceNotFoundException ex,HttpServletRequest request
    ){
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI());
    }
    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorResponse>handleInvalidRequestException(
            InvalidRequestException ex,HttpServletRequest request
    ){
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request.getRequestURI());
    }

    @ExceptionHandler(SlotUnavilableException.class)
    public ResponseEntity<ErrorResponse>handleSlotUnavilableException(
            SlotUnavilableException ex,HttpServletRequest request
    ){
        return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage(), request.getRequestURI());
    }

}
