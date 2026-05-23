package com.dilson.rg.reservatio_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Maps domain exceptions to HTTP problem details.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles business rule violations with an appropriate 4xx status.
     *
     * @param ex the business rule violation
     * @return a problem detail response
     */
    @ExceptionHandler(BusinessRuleViolationException.class)
    public ProblemDetail handleBusinessRuleViolation(BusinessRuleViolationException ex) {
        HttpStatus status = switch (ex) {
            case ReservationNotFoundException _ -> HttpStatus.NOT_FOUND;
            case ReservationSlotUnavailableException _ -> HttpStatus.CONFLICT;
            case ReservationAlreadyCancelledException _ -> HttpStatus.CONFLICT;
            default -> HttpStatus.BAD_REQUEST;
        };

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, ex.getMessage());
        problemDetail.setTitle("Business rule violation");
        return problemDetail;
    }
}
