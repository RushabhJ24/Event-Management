package com.practice.eventbooking.controller;

import com.practice.eventbooking.dto.AuthDto;
import com.practice.eventbooking.dto.BookingResponseDto;
import com.practice.eventbooking.dto.EventResponseDto;
import com.practice.eventbooking.entity.AppUser;
import com.practice.eventbooking.service.BookingService;
import com.practice.eventbooking.service.JwtService;
import com.practice.eventbooking.service.UserInfoService;

import com.practice.eventbooking.entity.AppUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Collections;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserInfoService service;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    private final BookingService bookingService;

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }

    @PostMapping("/addNewUser")
    public String addNewUser(@RequestBody AppUser userInfo) {
        return service.addUser(userInfo);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDto authDto){
        System.out.println("in login endpoint");
        String token = service.login(authDto);
        if(token!=null && !token.isEmpty())
            return ResponseEntity.ok( "Login Successfull");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login Failed");
    }


    @PostMapping("/generateToken")
    public String authenticateAndGetToken(@RequestBody AuthDto authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(authRequest.getUsername());
        } else {
            throw new UsernameNotFoundException("Invalid user request!");
        }
    }

    @GetMapping("/getAllBookings")
    public ResponseEntity<?> getAllBookings(@RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "2") int size){
        Page<BookingResponseDto> bookingResponseDtoList = bookingService.getAllBookings(page, size);
        return ResponseEntity.status(HttpStatus.OK).body(bookingResponseDtoList);
    }
}
