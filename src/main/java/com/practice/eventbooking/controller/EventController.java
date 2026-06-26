package com.practice.eventbooking.controller;

import com.practice.eventbooking.dto.EventRequestDto;
import com.practice.eventbooking.dto.EventResponseDto;
import com.practice.eventbooking.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/createEvent")
    public ResponseEntity<?> createEvent(@Valid @RequestBody EventRequestDto eventRequestDto){
        EventResponseDto eventResponseDto = eventService.createEvent(eventRequestDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(eventResponseDto);
    }

}
