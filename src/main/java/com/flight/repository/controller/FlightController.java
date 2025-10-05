package com.flight.repository.controller;

import com.flight.repository.model.Flight;
import com.flight.repository.service.FlightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {
    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping
    public ResponseEntity<Flight> create(@RequestBody Flight flight) {
        return ResponseEntity.ok(flightService.createFlight(flight));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Flight>> search(@RequestParam String source, @RequestParam String destination) {
        return ResponseEntity.ok(flightService.search(source, destination));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> get(@PathVariable Long id) {
        return flightService.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Flight> update(@RequestBody Flight flight) {
        return ResponseEntity.ok(flightService.update(flight));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        flightService.delete(id);
        return ResponseEntity.ok().build();
    }
}
