package com.practice.eventbooking.dto;

import com.practice.eventbooking.entity.AppUser;
import com.practice.eventbooking.entity.Booking;
import com.practice.eventbooking.entity.Event;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@Builder
@NoArgsConstructor
public class BookingResponseDto {
    private LocalDateTime bookingDate;
    private Integer noOfTickets;
    private Double totalAmount;
    private Booking.Status status;
}
