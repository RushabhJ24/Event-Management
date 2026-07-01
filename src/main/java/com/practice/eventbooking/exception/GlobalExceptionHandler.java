package com.practice.eventbooking.exception;

import com.practice.eventbooking.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.stream.Collectors;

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


    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<?> handleUsernameNotFound(UsernameNotFoundException ex) {
        return ResponseEntity
                .status(401)
                .body(Collections.singletonMap("error", ex.getMessage()));
    }

    @ExceptionHandler(RequiredNoOfTicketsNotAvailable.class)
    public ResponseEntity<?> handleTicketsNotAvailable(RequiredNoOfTicketsNotAvailable ex) {
        return ResponseEntity
                .status(401)
                .body(Collections.singletonMap("error", ex.getMessage()));
    }

    @ExceptionHandler(BookingNotFoundException.class)
    public ResponseEntity<?> bookingNotFoundException(BookingNotFoundException ex) {
        return ResponseEntity
                .status(401)
                .body(Collections.singletonMap("error", ex.getMessage()));
    }

    @ExceptionHandler(BookingAlreadyCancelledException.class)
    public ResponseEntity<?> bookingAlreadyCancelledException(BookingAlreadyCancelledException ex) {
        return ResponseEntity
                .status(401)
                .body(Collections.singletonMap("error", ex.getMessage()));
    }

    @ExceptionHandler(UnauthorizedBookingAccessException.class)
    public ResponseEntity<?> unauthorizedBookingAccessException(UnauthorizedBookingAccessException ex) {
        return ResponseEntity
                .status(403)
                .body(Collections.singletonMap("error", ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public  ResponseEntity<?> methodArgumentException(MethodArgumentNotValidException ex){
        String message =  ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err->err.getField() + " : " + err.getDefaultMessage())
                .collect(Collectors.joining(","));

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Collections.singletonMap("error", message));
    }

}
