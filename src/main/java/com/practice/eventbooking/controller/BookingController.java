package com.practice.eventbooking.controller;

import com.practice.eventbooking.dto.BookTicketDto;
import com.practice.eventbooking.dto.BookingResponseDto;
import com.practice.eventbooking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/common")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/booking")
    public ResponseEntity<?> createBooking (@RequestBody BookTicketDto request,
                                            @RequestParam Long eventId
                                            ) throws Exception {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Map<String, String> booking = null;
        try {
            booking = bookingService.createBooking(request, eventId, username);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

    @GetMapping("/cancelBooking")
    public ResponseEntity<?> cancelBooking(@RequestParam String bookingId){
        String response = bookingService.cancelBooking(bookingId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
