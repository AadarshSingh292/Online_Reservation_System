package com.reservation.model;

import java.time.LocalDate;

public class FlightReservation extends Reservation {
    public FlightReservation(String bookingId, Customer customer, String source, String destination,
                             LocalDate journeyDate, SeatPreference seatPreference) {
        super(bookingId, customer, source, destination, journeyDate, seatPreference);
    }

    @Override
    public ReservationType getReservationType() {
        return ReservationType.FLIGHT;
    }

    @Override
    public double calculateFare() {
        return 4200.0;
    }
}
