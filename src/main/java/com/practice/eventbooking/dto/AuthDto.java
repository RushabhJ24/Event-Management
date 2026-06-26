package com.practice.eventbooking.dto;

import com.practice.eventbooking.entity.Role;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class AuthDto {
    @NotBlank
    private String username;
    @NotBlank
    @Min(6)
    @Max(15)
    private String password;
    @NotBlank
    private Role role;
}
