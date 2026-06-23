package com.reservation.model;

import java.time.LocalDate;

public class BusReservation extends Reservation {
    public BusReservation(String bookingId, Customer customer, String source, String destination,
                          LocalDate journeyDate, SeatPreference seatPreference) {
        super(bookingId, customer, source, destination, journeyDate, seatPreference);
    }

    @Override
    public ReservationType getReservationType() {
        return ReservationType.BUS;
    }

    @Override
    public double calculateFare() {
        return 650.0;
    }
}
