package com.reservation.repository;

import com.reservation.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    void save(Reservation reservation);

    void update(Reservation reservation);

    List<Reservation> findAll();

    Optional<Reservation> findByBookingId(String bookingId);
}
