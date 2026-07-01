package com.practice.eventbooking;

import com.practice.eventbooking.entity.Booking;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventbookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventbookingApplication.class, args);

		System.out.println("Application Running");
	}
}
