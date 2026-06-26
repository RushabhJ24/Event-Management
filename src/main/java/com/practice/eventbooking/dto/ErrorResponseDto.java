package com.practice.eventbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
public class ErrorResponseDto {
    private String message;
    private Integer status;
    private LocalDateTime timestamp;
}
