package com.practice.eventbooking.dto;

import com.practice.eventbooking.entity.Booking;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public class BookTicketDto {
    private LocalDateTime createdAt = LocalDateTime.now() ;
    @NotBlank
    private Integer noOfTickets;
    @NotBlank
    private Double totalAmount;
    private Booking.Status status = Booking.Status.BOOKED;
    @NotBlank
    private Long event_id;
    @NotBlank
    private Long user_id;
}
