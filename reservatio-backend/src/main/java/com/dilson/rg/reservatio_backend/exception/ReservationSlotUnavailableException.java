package com.dilson.rg.reservatio_backend.exception;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Thrown when a reservation slot is already occupied.
 */
public class ReservationSlotUnavailableException extends BusinessRuleViolationException {

    public ReservationSlotUnavailableException(LocalDate date, LocalTime time) {
        super("Reservation slot already taken for date %s and time %s".formatted(date, time));
    }
}
