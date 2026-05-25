package com.example.bai2.controller;

import com.example.bai2.model.dto.request.TicketDTO;
import com.example.bai2.model.dto.response.ApiDataResponse;
import com.example.bai2.model.entity.Ticket;
import com.example.bai2.service.TicketService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@AllArgsConstructor
public class TicketController {
    private TicketService ticketService;

    @PostMapping("/book")
    public ResponseEntity<ApiDataResponse<Ticket>> bookTicket(@RequestBody TicketDTO ticketDTO) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Đặt vé thành công",
                ticketService.bookTicket(ticketDTO),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PostMapping("/cancel/{id}")
    public ResponseEntity<ApiDataResponse<Ticket>> cancelTicket(@PathVariable Long id){

    }
}
