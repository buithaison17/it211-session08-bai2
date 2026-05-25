package com.example.bai2.service;

import com.example.bai2.enums.TicketStatus;
import com.example.bai2.model.dto.request.TicketDTO;
import com.example.bai2.model.entity.Flight;
import com.example.bai2.model.entity.Ticket;
import com.example.bai2.repository.TicketRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class TicketService {
    private FlightService flightService;
    private TicketRepository ticketRepository;

    public Ticket bookTicket(TicketDTO ticketDTO) {
        Flight flight = flightService.findByFlightNumber(ticketDTO.getFlightNumber());
        return Ticket.builder()
                .passengerName(ticketDTO.getPassengerName())
                .flight(flight)
                .status(TicketStatus.BOOKED)
                .build();
    }

    public Ticket findById(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Vé không tồn tại"));
    }

    public Ticket cancelTicket(Long id) {
        Ticket ticket = findById(id);
        ticket.setStatus(TicketStatus.CANCELLED);
        return ticketRepository.save(ticket);
    }
}
