package com.rikkei.ss8.btth2.support.aop;

import com.rikkei.ss8.btth2.repository.FlightRepository;
import com.rikkei.ss8.btth2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class BusinessRuleAspect {
    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Before(value = "execution(* com.rikkei.ss8.btth2.service.TicketService.cancelTicket(..)) && args(ticketId)",
            argNames = "ticketId")
    public void blockCancelIfLessThan24Hours(Long ticketId) {
        var ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ticketId=" + ticketId));

        Long flightId = ticket.getFlight().getId();
        Integer hours = flightRepository.hoursUntilDeparture(flightId);
        if (hours == null) {
            throw new RuntimeException("Không đọc được giờ bay cho ticketId=" + ticketId);
        }
        if (hours < 24) {
            throw new RuntimeException("Không được hủy vé khi còn dưới 24 giờ trước giờ bay.");
        }
    }
}

