package com.practice.eventbooking.dto;

import com.practice.eventbooking.entity.Booking;

import java.time.LocalDateTime;

public class BookingResponseDto {
    private LocalDateTime bookingDate;
    private Integer noOfTickets;
    private Double totalAmount;
    private Booking.Status status;
    private Long eventName;
    private Long userName;
}
