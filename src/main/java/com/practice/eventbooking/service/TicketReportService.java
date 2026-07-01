package com.practice.eventbooking.service;

import com.practice.eventbooking.entity.Booking;
import com.practice.eventbooking.exception.BookingNotFoundException;
import com.practice.eventbooking.exception.UnauthorizedBookingAccessException;
import com.practice.eventbooking.repository.BookingRepo;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketReportService {

    private final DataSource dataSource;
    private final BookingRepo bookingRepo;

    public String generateReport(String bookingId) throws Exception {

        Optional<Booking> optionalBooking = bookingRepo.findById(bookingId);

        if(!optionalBooking.isPresent()){
            throw new BookingNotFoundException("Booking with this Booking Id does not exist.");
        }

        Booking booking = optionalBooking.get();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        if(!username.equals(booking.getUser().getUsername())){
            throw new UnauthorizedBookingAccessException("You are unauthorized to get the ticket");
        }
        // Load JRXML
        InputStream inputStream = getClass()
                .getResourceAsStream("/reports/TicketReport.jrxml");

        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();
        params.put("bookingId", booking.getBookingId());
        params.put("eventName", booking.getEvent().getName().toUpperCase());
        params.put("eventDate", String.valueOf(booking.getEvent().getEventDate()));
        params.put("eventTime", booking.getEvent().getEventTime().format(DateTimeFormatter.ofPattern("hh:mm a")));
        params.put("eventAttendee", booking.getUser().getUsername().toUpperCase());
        params.put("noOfTickets", String.valueOf(booking.getNoOfTickets()));
        params.put("eventPrice", String.valueOf(booking.getTotalAmount()));
        params.put("venue", booking.getEvent().getVenue());

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource(1));

        byte[] pdfBytes =
                JasperExportManager.exportReportToPdf(jasperPrint);

        return Base64.getEncoder().encodeToString(pdfBytes);

    }
}
