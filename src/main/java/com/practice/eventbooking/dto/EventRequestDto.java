package com.practice.eventbooking.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class EventRequestDto {
    @NotBlank
    private String name;
    @NotBlank
    private String description;
    @NotBlank
    private String venue;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate eventDate;
    @JsonFormat(pattern = "hh:mm a")
    @NotBlank
    private LocalTime eventTime;
//    @NotBlank
    @NotBlank
    private Integer totalSeats;
    private Integer availableSeats;
    @NotBlank
    private Double ticketPrice;
}
