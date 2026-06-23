package com.reservation.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public abstract class Reservation {
    private String bookingId;
    private Customer customer;
    private String source;
    private String destination;
    private LocalDate journeyDate;
    private SeatPreference seatPreference;
    private ReservationStatus status;
    private LocalDateTime bookingTime;

    public Reservation(String bookingId, Customer customer, String source, String destination,
                       LocalDate journeyDate, SeatPreference seatPreference) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.source = source;
        this.destination = destination;
        this.journeyDate = journeyDate;
        this.seatPreference = seatPreference;
        this.status = ReservationStatus.CONFIRMED;
        this.bookingTime = LocalDateTime.now();
    }

    public abstract ReservationType getReservationType();

    public abstract double calculateFare();

    public void cancel() {
        status = ReservationStatus.CANCELLED;
    }

    public String getShortDetails() {
        return bookingId + " | " + getReservationType() + " | " + customer.getName()
                + " | " + source + " to " + destination
                + " | Date: " + journeyDate
                + " | Seat: " + seatPreference
                + " | Fare: Rs." + calculateFare()
                + " | " + status;
    }

    public String toFileLine() {
        return bookingId + "," + getReservationType() + "," + customer.getName() + ","
                + customer.getAge() + "," + customer.getGender() + "," + customer.getPhone() + ","
                + customer.getEmail() + "," + source + "," + destination + "," + journeyDate + ","
                + seatPreference + "," + calculateFare() + "," + status + "," + bookingTime;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public SeatPreference getSeatPreference() {
        return seatPreference;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }
}
