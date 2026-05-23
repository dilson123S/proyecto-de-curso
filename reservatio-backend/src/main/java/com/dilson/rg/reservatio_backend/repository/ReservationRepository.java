package com.dilson.rg.reservatio_backend.repository;

import java.time.LocalTime;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dilson.rg.reservatio_backend.entity.ReservationEntity;
import com.dilson.rg.reservatio_backend.entity.ReservationStatus;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {

    /**
     * Checks whether an active reservation already exists for the given slot.
     */
    boolean existsByDateAndTimeAndStatusNot(LocalDate date, LocalTime time, ReservationStatus status);
}
