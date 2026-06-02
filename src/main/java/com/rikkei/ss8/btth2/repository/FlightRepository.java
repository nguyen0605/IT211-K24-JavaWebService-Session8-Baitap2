package com.rikkei.ss8.btth2.repository;

import com.rikkei.ss8.btth2.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    Optional<Flight> findByFlightNumber(String flightNumber);

    @Modifying
    @Transactional
    @Query("update Flight f set f.availableSeats = f.availableSeats - 1 where f.id = :flightId and f.availableSeats > 0")
    int takeOneSeat(@Param("flightId") Long flightId);

    @Query(value = "select timestampdiff(HOUR, current_timestamp(), f.departure_time) from flights f where f.id = :flightId",
            nativeQuery = true)
    Integer hoursUntilDeparture(@Param("flightId") Long flightId);
}

