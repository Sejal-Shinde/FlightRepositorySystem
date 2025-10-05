package com.flight.repository.service;

import com.flight.repository.model.Flight;
import com.flight.repository.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightService {
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Flight createFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    public Optional<Flight> getById(Long id) {
        return flightRepository.findById(id);
    }

    public List<Flight> search(String source, String destination) {
        return flightRepository.findBySourceAndDestination(source, destination);
    }

    public Flight update(Flight flight) {
        return flightRepository.save(flight);
    }

    public void delete(Long id) {
        flightRepository.deleteById(id);
    }
}
