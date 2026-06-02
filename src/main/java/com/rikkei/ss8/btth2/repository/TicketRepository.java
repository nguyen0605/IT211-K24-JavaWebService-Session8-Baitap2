package com.rikkei.ss8.btth2.repository;

import com.rikkei.ss8.btth2.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}

