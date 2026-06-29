package com.practice.eventbooking.repository;

import com.practice.eventbooking.entity.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventRepo extends JpaRepository<Event, Long> {

    Page<Event> findByEventDateGreaterThanEqual(LocalDate eventDate, Pageable pageable);
}
