package com.dilson.rg.reservatio_backend.mapper;

import com.dilson.rg.reservatio_backend.dto.CreateReservationRequest;
import com.dilson.rg.reservatio_backend.dto.ReservationResponse;
import com.dilson.rg.reservatio_backend.entity.ReservationEntity;

/**
 * Maps between reservation entities and DTOs.
 */
public final class ReservationMapper {

    private ReservationMapper() {
    }

    /**
     * Converts a create request into a new entity without an identifier or status.
     *
     * @param request validated reservation data
     * @return a new reservation entity
     */
    public static ReservationEntity toEntity(CreateReservationRequest request) {
        ReservationEntity entity = new ReservationEntity();
        entity.setCustomerName(request.customerName());
        entity.setDate(request.date());
        entity.setTime(request.time());
        entity.setService(request.service());
        return entity;
    }

    /**
     * Converts a persisted entity into an API response.
     *
     * @param entity the reservation entity
     * @return the API representation
     */
    public static ReservationResponse toResponse(ReservationEntity entity) {
        return new ReservationResponse(
                entity.getId(),
                entity.getCustomerName(),
                entity.getDate(),
                entity.getTime(),
                entity.getService(),
                entity.getStatus()
        );
    }
}
