package com.example.bai2.service;

import com.example.bai2.model.entity.Flight;
import com.example.bai2.repository.FlightRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class FlightService {
    private final FlightRepository flightRepository;

    public Flight findByFlightNumber(String flightNumber) {
        return flightRepository.findByFlightNumber(flightNumber).orElseThrow(() -> new NoSuchElementException("Chuyến bay không tồn tại"));
    }
}
