package com.practice.eventbooking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Booking {

    public enum Status{
                BOOKED,
                CANCELLED
    }
    @Id
    private String bookingId;
    private LocalDateTime bookingDate;
    private Integer noOfTickets;
    private Double totalAmount;
    @Enumerated(EnumType.STRING)
    private Status status;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

}
