package com.practice.eventbooking.dto;

import com.practice.eventbooking.entity.Booking;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookTicketDto {
    private LocalDateTime createdAt = LocalDateTime.now() ;
    @NotBlank
    private Integer noOfTickets;
}
