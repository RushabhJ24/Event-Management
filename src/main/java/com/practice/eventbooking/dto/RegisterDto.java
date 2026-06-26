package com.practice.eventbooking.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterDto {
    @NotBlank
    private String Name;
    @NotBlank
    private String username;
    @NotBlank
    @Min(6)
    @Max(15)
    private String password;
}
