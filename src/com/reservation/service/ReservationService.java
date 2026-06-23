package com.reservation.service;

import com.reservation.exception.InvalidBookingException;
import com.reservation.model.BusReservation;
import com.reservation.model.Customer;
import com.reservation.model.FlightReservation;
import com.reservation.model.Reservation;
import com.reservation.model.ReservationType;
import com.reservation.model.SeatPreference;
import com.reservation.model.TrainReservation;
import com.reservation.repository.ReservationRepository;
import com.reservation.util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

public class ReservationService {
    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public Reservation bookReservation(String name, int age, String gender, String phone, String email,
                                       String source, String destination, LocalDate date,
                                       ReservationType type, SeatPreference seatPreference)
            throws InvalidBookingException {

        validateBooking(name, age, phone, email, source, destination, date);

        Customer customer = new Customer(name, age, gender, phone, email);
        String bookingId = IdGenerator.createBookingId();
        Reservation reservation = createReservationObject(bookingId, customer, source, destination,
                date, type, seatPreference);

        repository.save(reservation);
        return reservation;
    }

    public List<Reservation> getAllReservations() {
        return repository.findAll();
    }

    public void cancelReservation(String bookingId) throws InvalidBookingException {
        Reservation reservation = repository.findByBookingId(bookingId)
                .orElseThrow(() -> new InvalidBookingException("Booking ID not found."));
        reservation.cancel();
        repository.update(reservation);
    }

    private Reservation createReservationObject(String bookingId, Customer customer, String source,
                                                String destination, LocalDate date,
                                                ReservationType type, SeatPreference seatPreference) {
        if (type == ReservationType.BUS) {
            return new BusReservation(bookingId, customer, source, destination, date, seatPreference);
        } else if (type == ReservationType.TRAIN) {
            return new TrainReservation(bookingId, customer, source, destination, date, seatPreference);
        } else {
            return new FlightReservation(bookingId, customer, source, destination, date, seatPreference);
        }
    }

    private void validateBooking(String name, int age, String phone, String email,
                                 String source, String destination, LocalDate date)
            throws InvalidBookingException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidBookingException("Name is required.");
        }

        if (age <= 0 || age > 120) {
            throw new InvalidBookingException("Please enter a valid age.");
        }

        if (phone == null || phone.trim().length() < 10) {
            throw new InvalidBookingException("Phone number must have at least 10 digits.");
        }

        if (email == null || !email.contains("@")) {
            throw new InvalidBookingException("Please enter a valid email.");
        }

        if (source == null || source.trim().isEmpty() || destination == null || destination.trim().isEmpty()) {
            throw new InvalidBookingException("Source and destination are required.");
        }

        if (source.equalsIgnoreCase(destination)) {
            throw new InvalidBookingException("Source and destination cannot be same.");
        }

        if (date == null || date.isBefore(LocalDate.now())) {
            throw new InvalidBookingException("Journey date cannot be in the past.");
        }
    }
}
