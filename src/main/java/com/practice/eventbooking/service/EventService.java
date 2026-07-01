package com.practice.eventbooking.service;

import com.practice.eventbooking.dto.EventRequestDto;
import com.practice.eventbooking.dto.EventResponseDto;
import com.practice.eventbooking.entity.Event;
import com.practice.eventbooking.exception.EventNotFoundException;
import com.practice.eventbooking.repository.EventRepo;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    private final EventRepo eventRepo;

    public EventService(EventRepo eventRepo) {
        this.eventRepo = eventRepo;
    }


    public EventResponseDto createEvent(EventRequestDto eventRequestDto){
        Event event = new Event();
        event.setName(eventRequestDto.getName());
        event.setEventDate(eventRequestDto.getEventDate());
        event.setVenue(eventRequestDto.getVenue());
        event.setDescription(eventRequestDto.getDescription());
        event.setTotalSeats(eventRequestDto.getTotalSeats());
        event.setAvailableSeats(eventRequestDto.getTotalSeats());
        event.setTicketPrice(eventRequestDto.getTicketPrice());
        event.setEventTime(eventRequestDto.getEventTime());
        Event save = eventRepo.save(event);

        EventResponseDto responseDto = new EventResponseDto(save.getName(),
                save.getDescription(), save.getVenue(), save.getEventDate(), save.getEventTime(),
                save.getAvailableSeats(), save.getTicketPrice());

        return responseDto;
    }

    public Page<EventResponseDto> getEvents(LocalDate date, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<Event> eventList = eventRepo.findByEventDateGreaterThanEqual(date, pageable);
         return eventList.map(this::mapToResponse);
    }

    public EventResponseDto mapToResponse(Event event){

        return EventResponseDto.builder().name(event.getName())
                .description(event.getDescription())
                .venue(event.getVenue())
                .eventDate(event.getEventDate())
                .eventTime(event.getEventTime())
                .availableSeats(event.getAvailableSeats())
                .ticketPrice(event.getTicketPrice()).build();
    }

    public String updateEvent(@Valid EventRequestDto eventRequestDto, Long eventId) {
        Optional<Event> event = eventRepo.findById(eventId);
        if(event.isEmpty()){
            throw new EventNotFoundException("No such Event exist");
        }
        Event event1 = event.get();
        event1.setName(eventRequestDto.getName());
        event1.setDescription(eventRequestDto.getDescription());
        event1.setVenue(eventRequestDto.getVenue());
        event1.setEventDate(eventRequestDto.getEventDate());
        event1.setEventTime(eventRequestDto.getEventTime());
        event1.setTotalSeats(eventRequestDto.getTotalSeats());
        event1.setAvailableSeats(eventRequestDto.getAvailableSeats());
        event1.setTicketPrice(eventRequestDto.getTicketPrice());

        eventRepo.save(event1);

        return "Updated";
    }

    public String deleteEvent(Long eventId){
        Optional<Event> event = eventRepo.findById(eventId);
        if(event.isEmpty()){
            throw new EventNotFoundException("No such Event exist");
        }
        Event event1 = event.get();

        eventRepo.deleteById(eventId);

        return "Deleted successfully";
    }
}
