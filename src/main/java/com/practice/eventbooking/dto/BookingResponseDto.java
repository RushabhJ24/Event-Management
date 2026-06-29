package com.practice.eventbooking.dto;

import com.practice.eventbooking.entity.Booking;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookingResponseDto {
    private LocalDateTime bookingDate;
    private Integer noOfTickets;
    private Double totalAmount;
    private Booking.Status status;
    private Long eventName;
    private Long userName;
}
