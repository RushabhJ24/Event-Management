package com.practice.eventbooking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AddEventDto {
    @NotBlank
    private String name;
    @NotBlank
    private String description;
    private String venue;
    @NotBlank
    private LocalDate eventDate;
    @NotBlank
    private Integer totalSeats;
    @NotBlank
    private Double ticketPrice;
}
