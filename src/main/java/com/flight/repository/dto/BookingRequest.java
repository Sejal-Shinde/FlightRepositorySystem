package com.flight.repository.dto;

import lombok.Data;

@Data
public class BookingRequest {
    private Long userId;
    private Long flightId;
    private Integer seats;
}
