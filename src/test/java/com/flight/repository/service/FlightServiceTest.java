package com.flight.repository.service;

import com.flight.repository.model.Flight;
import com.flight.repository.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class FlightServiceTest {

    @Test
    public void testCreateFlight() {
        FlightRepository repo = Mockito.mock(FlightRepository.class);
        FlightService service = new FlightService(repo);

        Flight f = Flight.builder().airline("TestAir").source("A").destination("B").seatsAvailable(10).price(100.0).build();
        when(repo.save(any(Flight.class))).thenReturn(f);

        Flight created = service.createFlight(f);
        assertNotNull(created);
        assertEquals("TestAir", created.getAirline());
    }
}
