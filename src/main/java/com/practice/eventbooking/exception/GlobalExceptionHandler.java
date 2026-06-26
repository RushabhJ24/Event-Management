package com.practice.eventbooking.exception;

import com.practice.eventbooking.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<?> notFoundException(EventNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponseDto(ex.getMessage(), 404, LocalDateTime.now()));
    }

    @ExceptionHandler(UnauthorizedUser.class)
    public ResponseEntity<?> UnauthorizedUserException(UnauthorizedUser ex){
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new ErrorResponseDto(ex.getMessage(), 403, LocalDateTime.now()));
    }
}
