package com.practice.eventbooking.repository;

import com.practice.eventbooking.entity.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepo extends JpaRepository<Booking, String> {

    public Page<Booking> findAllByUserId(Long userId, Pageable pageable);
}
