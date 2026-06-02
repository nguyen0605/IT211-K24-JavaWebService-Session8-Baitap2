package com.rikkei.ss8.btth2.service;

public interface TicketService {
    long bookTicket(String flightNumber, String passengerName);

    void cancelTicket(Long ticketId);
}

