package com.dilson.rg.reservatio_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dilson.rg.reservatio_backend.dto.CreateReservationRequest;
import com.dilson.rg.reservatio_backend.dto.ReservationResponse;
import com.dilson.rg.reservatio_backend.entity.ReservationEntity;
import com.dilson.rg.reservatio_backend.entity.ReservationStatus;
import com.dilson.rg.reservatio_backend.exception.ReservationAlreadyCancelledException;
import com.dilson.rg.reservatio_backend.exception.ReservationNotFoundException;
import com.dilson.rg.reservatio_backend.exception.ReservationSlotUnavailableException;
import com.dilson.rg.reservatio_backend.mapper.ReservationMapper;
import com.dilson.rg.reservatio_backend.repository.ReservationRepository;

/**
 * Contains business logic for reservation management.
 */
@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    /**
     * Creates a reservation only if no active reservation exists for the same date and time.
     *
     * @param request validated reservation data
     * @return the created reservation
     * @throws ReservationSlotUnavailableException if the slot is already taken
     */
    @Transactional
    public ReservationResponse createReservation(CreateReservationRequest request) {
        if (reservationRepository.existsByDateAndTimeAndStatusNot(
                request.date(),
                request.time(),
                ReservationStatus.CANCELLED)) {
            throw new ReservationSlotUnavailableException(request.date(), request.time());
        }

        ReservationEntity entity = ReservationMapper.toEntity(request);
        entity.setStatus(ReservationStatus.PENDING);
        ReservationEntity saved = reservationRepository.save(entity);
        return ReservationMapper.toResponse(saved);
    }

    /**
     * Cancels a reservation by its identifier.
     *
     * @param id the reservation identifier
     * @return the cancelled reservation
     * @throws ReservationNotFoundException if the reservation does not exist
     * @throws ReservationAlreadyCancelledException if the reservation is already cancelled
     */
    @Transactional
    public ReservationResponse cancelReservation(Long id) {
        ReservationEntity entity = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));

        if (entity.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationAlreadyCancelledException(id);
        }

        entity.setStatus(ReservationStatus.CANCELLED);
        ReservationEntity saved = reservationRepository.save(entity);
        return ReservationMapper.toResponse(saved);
    }
}
