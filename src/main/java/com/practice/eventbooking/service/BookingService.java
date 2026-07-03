package com.practice.eventbooking.service;

import com.practice.eventbooking.dto.BookTicketDto;
import com.practice.eventbooking.dto.BookingResponseDto;
import com.practice.eventbooking.entity.AppUser;
import com.practice.eventbooking.entity.Booking;
import com.practice.eventbooking.entity.Event;
import com.practice.eventbooking.exception.*;
import com.practice.eventbooking.repository.AppUserRepo;
import com.practice.eventbooking.repository.BookingRepo;
import com.practice.eventbooking.repository.EventRepo;
import com.practice.eventbooking.util.Utility;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepo bookingRepo;
    private final EventRepo eventRepo;
    private final AppUserRepo appUserRepo;
    private final Utility utility;
    private final TicketReportService ticketReportService;
    private final EmailService emailService;

    @Async
    public Map<String,String> createBooking(BookTicketDto bookTicketDto,
                                            Long eventId, String username) throws Exception {
        Booking booking = new Booking();
        Optional<Event> event = eventRepo.findById(eventId);
        Optional<AppUser> user = appUserRepo.findByUsername(username);
        booking.setBookingDate(bookTicketDto.getCreatedAt());
        if(!event.isPresent()){
          throw new EventNotFoundException("The given event does not exist");
        }
        if(event.get().getAvailableSeats()< bookTicketDto.getNoOfTickets()) {
            throw new RequiredNoOfTicketsNotAvailable("Required tickets not available");
        }
        if(!user.isPresent()){
            throw new EventNotFoundException("The given user does not exist");
        }
        Double ticketPrice = event.get().getTicketPrice();
        Double totalPrice = ticketPrice * bookTicketDto.getNoOfTickets();
        booking.setBookingId(utility.generateUniqueId());
        booking.setEvent(event.get());
        booking.setUser(user.get());
        booking.setNoOfTickets(bookTicketDto.getNoOfTickets());
        booking.setTotalAmount(totalPrice);
        booking.setStatus(Booking.Status.BOOKED);


        Booking finalBooking = bookingRepo.save(booking);
        event.get().setAvailableSeats(event.get().getAvailableSeats()
                - bookTicketDto.getNoOfTickets());

        eventRepo.save(event.get());

        String subject = "🎟️ Ticket Booking Confirmation";

        String body = """
                <html>
                <body style="font-family: Arial, sans-serif;">
                
                <h2>Booking Confirmed ✅</h2>
                
                <p>Dear %s,</p>
                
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
                        finalBooking.getUser().getName(),
                        finalBooking.getEvent().getName(),
                        finalBooking.getBookingId(),
                        finalBooking.getEvent().getName(),
                        finalBooking.getEvent().getEventDate(),
                        finalBooking.getEvent().getVenue()
                );
        String pdf = null;
        try {
            pdf = ticketReportService.generateReport(finalBooking.getBookingId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        emailService.sendTicketEmail(finalBooking.getUser().getUsername(),
                subject,
                body,
                pdf,
                finalBooking.getBookingId()
                );


        LocalDate bookingDate = LocalDate.from(bookTicketDto.getCreatedAt());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = bookingDate.format(formatter);
        return Map.of(
                "BookingId : " , finalBooking.getBookingId(),
                "Event Name : ", finalBooking.getEvent().getName(),
                "Event Date : ", String.valueOf(finalBooking.getEvent().getEventDate()),
                "Booking Date : ", String.valueOf(finalBooking.getBookingDate())

        );
//        return "Booking for " + formattedDate +" for the event "
//                + event.get().getName() + " done successfully with booking id " + finalBooking.getBookingId();
    }

    @Transactional
    public String cancelBooking(String bookingId){
        Optional<Booking> bookingOptional = bookingRepo.findById(bookingId);
        if(!bookingOptional.isPresent()){
            throw new BookingNotFoundException("Booking is not found");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();


        Booking booking = bookingOptional.get();
        if(!username.equals(booking.getUser().getUsername())){
            throw new UnauthorizedBookingAccessException("You are not authorized to cancel this booking.");
        }
        Booking.Status status = booking.getStatus();
        if(status == Booking.Status.CANCELLED){
            throw new BookingAlreadyCancelledException("Booking is already cancelled");
        }

        booking.setStatus(Booking.Status.CANCELLED);
        bookingRepo.save(booking);

        Event event = booking.getEvent();
        event.setAvailableSeats(event.getAvailableSeats() + booking.getNoOfTickets());
        eventRepo.save(event);

        return "Booking is cancelled.";
    }

    public Page<BookingResponseDto> getAllBookings(int page, int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Optional<AppUser> appUser = appUserRepo.findByUsername(username);
        if(!appUser.isPresent()){
            throw new UsernameNotFoundException("User with this username does not exist.");
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<Booking> bookingPage = bookingRepo.findAllByUserId(appUser.get().getId(), pageable);

        Page<BookingResponseDto> map = bookingPage.map(a -> mapToBookingResponseDto(a));
        return map;
    }

    private BookingResponseDto mapToBookingResponseDto(Booking a) {
        BookingResponseDto bookingResponseDto = new BookingResponseDto();
        bookingResponseDto.setBookingDate(a.getBookingDate());
        bookingResponseDto.setStatus(a.getStatus());
        bookingResponseDto.setTotalAmount(a.getTotalAmount());
        bookingResponseDto.setNoOfTickets(a.getNoOfTickets());
        return bookingResponseDto;
    }
}
