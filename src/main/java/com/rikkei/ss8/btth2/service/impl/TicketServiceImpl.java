package com.rikkei.ss8.btth2.service.impl;

import com.rikkei.ss8.btth2.entity.Ticket;
import com.rikkei.ss8.btth2.repository.FlightRepository;
import com.rikkei.ss8.btth2.repository.TicketRepository;
import com.rikkei.ss8.btth2.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {
    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    @Override
    @Transactional
    public long bookTicket(String flightNumber, String passengerName) {
        var flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyến bay: " + flightNumber));

        int updated = flightRepository.takeOneSeat(flight.getId());
        if (updated == 0) {
            throw new RuntimeException("Hết vé cho chuyến bay: " + flightNumber);
        }

        Ticket ticket = new Ticket();
        ticket.setPassengerName(passengerName);
        ticket.setFlight(flight);
        ticket.setStatus("BOOKED");

        return ticketRepository.save(ticket).getId();
    }

    @Override
    @Transactional
    public void cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ticketId=" + ticketId));
        ticket.setStatus("CANCELED");
        ticketRepository.save(ticket);
    }
}

