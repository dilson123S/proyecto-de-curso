package com.dilson.rg.reservatio_backend.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.dilson.rg.reservatio_backend.entity.ReservationStatus;

/**
 * API representation of a reservation.
 */
public record ReservationResponse(
        Long id,
        String customerName,
        LocalDate date,
        LocalTime time,
        String service,
        ReservationStatus status
) {
}
