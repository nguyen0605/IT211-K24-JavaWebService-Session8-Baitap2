package com.rikkei.ss8.btth2.controller;

import com.rikkei.ss8.btth2.dto.BookTicketRequest;
import com.rikkei.ss8.btth2.dto.BookTicketResponse;
import com.rikkei.ss8.btth2.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping("/book")
    public ResponseEntity<BookTicketResponse> book(@Valid @RequestBody BookTicketRequest request) {
        long ticketId = ticketService.bookTicket(request.flightNumber(), request.passengerName());
        return ResponseEntity.ok(new BookTicketResponse(ticketId));
    }

    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<Void> cancel(@PathVariable Long ticketId) {
        ticketService.cancelTicket(ticketId);
        return ResponseEntity.ok().build();
    }
}

