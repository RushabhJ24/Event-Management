package com.practice.eventbooking.service;

import com.practice.eventbooking.dto.EventRequestDto;
import com.practice.eventbooking.dto.EventResponseDto;
import com.practice.eventbooking.entity.Event;
import com.practice.eventbooking.repository.EventRepo;
import org.springframework.stereotype.Service;

import java.util.List;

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
        Event save = eventRepo.save(event);

        EventResponseDto responseDto = new EventResponseDto(save.getName(),
                save.getDescription(), save.getVenue(), save.getEventDate(),
                save.getAvailableSeats(), save.getTicketPrice());

        return responseDto;
    }

    public List<Event> getEvents(){
        List<Event> allEvents = eventRepo.findAll();


        return allEvents;
    }
}
