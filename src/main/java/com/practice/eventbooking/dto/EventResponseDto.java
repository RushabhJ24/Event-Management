package com.practice.eventbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventResponseDto {
    private String name;
    private String description;
    private String venue;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private Integer availableSeats;
    private Double ticketPrice;
}
