package com.reservation.model;

import java.time.LocalDate;

public class TrainReservation extends Reservation {
    public TrainReservation(String bookingId, Customer customer, String source, String destination,
                            LocalDate journeyDate, SeatPreference seatPreference) {
        super(bookingId, customer, source, destination, journeyDate, seatPreference);
    }

    @Override
    public ReservationType getReservationType() {
        return ReservationType.TRAIN;
    }

    @Override
    public double calculateFare() {
        return 950.0;
    }
}
