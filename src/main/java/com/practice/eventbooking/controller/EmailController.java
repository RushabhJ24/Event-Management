package com.practice.eventbooking.controller;

import com.practice.eventbooking.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendMail(
            @RequestParam String pdfBase64,
            @RequestParam String bookingId,
            @RequestParam String eventName,
            @RequestParam String eventDate,
            @RequestParam String venue) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();



        String subject = "🎟️ Ticket Booking Confirmation";

        String body = """
                <html>
                <body style="font-family: Arial, sans-serif;">
                
                <h2>Booking Confirmed ✅</h2>
                
                <p>Dear Customer,</p>
                
                <p>
                    Thank you for booking your ticket for
                    <strong>%s</strong>.
                </p>
                
                <h3>Booking Details</h3>
                
                <ul>
                    <li><b>Booking ID:</b> %s</li>
                    <li><b>Event:</b> %s</li>
                    <li><b>Date:</b> %s</li>
                    <li><b>Venue:</b> %s</li>
                </ul>
                
                <p>
                    Your event ticket is attached as a PDF in this email.
                    Please present the ticket at the entry gate.
                </p>
                
                <p>
                    We look forward to seeing you at the event!
                </p>
                
                <br>
                
                <p>
                    Regards,<br>
                    Event Booking Team
                </p>
                
                </body>
                </html>
                """
                .formatted(
                        eventName,
                        bookingId,
                        eventName,
                        eventDate,
                        venue
                );

        emailService.sendTicketEmail(
                username,
                subject,
                body,
                pdfBase64,
                bookingId
        );

        return "Email sent successfully!";
    }
}