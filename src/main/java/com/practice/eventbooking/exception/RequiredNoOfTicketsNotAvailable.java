package com.practice.eventbooking.exception;

public class RequiredNoOfTicketsNotAvailable extends RuntimeException {
    public RequiredNoOfTicketsNotAvailable(String message) {
        super(message);
    }
}
