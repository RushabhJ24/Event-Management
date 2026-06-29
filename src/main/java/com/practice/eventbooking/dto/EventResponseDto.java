package com.practice.eventbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventResponseDto {
    private String name;
    private String description;
    private String venue;
    private LocalDate eventDate;
    private Integer availableSeats;
    private Double ticketPrice;
}
