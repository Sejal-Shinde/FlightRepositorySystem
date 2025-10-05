package com.flight.repository.controller;

import com.flight.repository.dto.BookingRequest;
import com.flight.repository.model.Booking;
import com.flight.repository.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) { this.bookingService = bookingService; }

    @PostMapping
    public ResponseEntity<?> book(@RequestBody BookingRequest req) {
        try {
            Booking booking = bookingService.book(req.getUserId(), req.getFlightId(), req.getSeats());
            return ResponseEntity.ok(booking);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
