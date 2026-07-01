package com.practice.eventbooking.service;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;


    public void sendTicketEmail(
            String to,
            String subject,
            String body,
            String pdfBase64,
            String bookingId) {

        try {

            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setFrom(new InternetAddress(fromEmail, "Event Booking Team"));
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true);

            // Convert Base64 to byte[]
            byte[] pdfBytes = Base64.getDecoder().decode(pdfBase64);


            System.out.println("PDF Size = " + pdfBytes.length + " bytes");
            System.out.println("PDF Size = " + (pdfBytes.length / 1024.0) + " KB");


            ByteArrayResource pdfAttachment =
                    new ByteArrayResource(pdfBytes);

//            helper.addAttachment(
//                    "Ticket-" + bookingId + ".pdf",
//                    pdfAttachment
//            );

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to send ticket email",
                    e
            );
        }
    }
}