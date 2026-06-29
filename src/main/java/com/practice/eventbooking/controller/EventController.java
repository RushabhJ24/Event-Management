package com.practice.eventbooking.controller;

import com.practice.eventbooking.dto.EventRequestDto;
import com.practice.eventbooking.dto.EventResponseDto;
import com.practice.eventbooking.service.EventService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/admin/createEvent")
    public ResponseEntity<?> createEvent(@Valid @RequestBody EventRequestDto eventRequestDto){
        EventResponseDto eventResponseDto = eventService.createEvent(eventRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventResponseDto);
    }

    @GetMapping("/common/getAllEvents")
    public ResponseEntity<?> getAllEvent(@RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "2") int size){
        Page<EventResponseDto> eventResponseDtoList = eventService.getEvents(LocalDate.now(), page, size);
        return ResponseEntity.status(HttpStatus.OK).body(eventResponseDtoList);
    }

    @PutMapping("/admin/updateEvent")
    public ResponseEntity<?> updateEvent(@Valid @RequestBody EventRequestDto eventRequestDto, @RequestParam Long eventId){
        String response = eventService.updateEvent(eventRequestDto, eventId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/admin/deleteEvent")
    public ResponseEntity<?> deleteEvent(@RequestParam Long eventId){
        String response = eventService.deleteEvent(eventId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
