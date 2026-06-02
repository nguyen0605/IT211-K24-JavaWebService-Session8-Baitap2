package com.rikkei.ss8.btth2.dto;

import jakarta.validation.constraints.NotBlank;

public record BookTicketRequest(
        @NotBlank(message = "flightNumber không được để trống")
        String flightNumber,
        @NotBlank(message = "passengerName không được để trống")
        String passengerName
) {
}

