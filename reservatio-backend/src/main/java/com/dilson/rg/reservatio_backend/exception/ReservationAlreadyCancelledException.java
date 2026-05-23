package com.dilson.rg.reservatio_backend.exception;

/**
 * Thrown when attempting to cancel a reservation that is already cancelled.
 */
public class ReservationAlreadyCancelledException extends BusinessRuleViolationException {

    public ReservationAlreadyCancelledException(Long id) {
        super("Reservation with id %d is already cancelled".formatted(id));
    }
}
