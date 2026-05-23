package com.dilson.rg.reservatio_backend.exception;

/**
 * Base exception for business rule violations in the reservation domain.
 */
public abstract class BusinessRuleViolationException extends RuntimeException {

    protected BusinessRuleViolationException(String message) {
        super(message);
    }
}
