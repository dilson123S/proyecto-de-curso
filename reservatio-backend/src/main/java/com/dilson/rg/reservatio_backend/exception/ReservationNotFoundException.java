package com.dilson.rg.reservatio_backend.exception;

/**
 * Thrown when a reservation cannot be found by its identifier.
 */
public class ReservationNotFoundException extends BusinessRuleViolationException {

    public ReservationNotFoundException(Long id) {
        super("Reservation not found with id %d".formatted(id));
    }
}
