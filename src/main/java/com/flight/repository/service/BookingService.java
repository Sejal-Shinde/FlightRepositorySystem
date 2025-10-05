package com.flight.repository.service;

import com.flight.repository.model.Booking;
import com.flight.repository.model.Flight;
import com.flight.repository.model.User;
import com.flight.repository.repository.BookingRepository;
import com.flight.repository.repository.FlightRepository;
import com.flight.repository.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, FlightRepository flightRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Booking book(Long userId, Long flightId, Integer seats) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Flight flight = flightRepository.findById(flightId).orElseThrow(() -> new IllegalArgumentException("Flight not found"));

        if (flight.getSeatsAvailable() < seats) {
            throw new IllegalArgumentException("Not enough seats available");
        }

        double total = flight.getPrice() * seats;
        if (user.getWallet().getBalance() < total) {
            throw new IllegalArgumentException("Insufficient wallet balance");
        }

        flight.setSeatsAvailable(flight.getSeatsAvailable() - seats);
        user.getWallet().setBalance(user.getWallet().getBalance() - total);

        flightRepository.save(flight);
        userRepository.save(user);

        Booking booking = Booking.builder()
                .flight(flight)
                .user(user)
                .seatsBooked(seats)
                .totalPrice(total)
                .build();

        return bookingRepository.save(booking);
    }
}
