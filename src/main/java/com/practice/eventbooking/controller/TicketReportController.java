package com.practice.eventbooking.controller;

import com.practice.eventbooking.service.TicketReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class TicketReportController {

    @Autowired
    private TicketReportService reportService;

    @GetMapping("/getTicketReport")
    public ResponseEntity<?> getReport(@RequestParam String bookingId) throws Exception {
        String pdf = reportService.generateReport(bookingId);

        return ResponseEntity.ok(
                Map.of(
                        "fileName", "event-report.pdf",
                        "content", pdf
                )
        );

    }
}
