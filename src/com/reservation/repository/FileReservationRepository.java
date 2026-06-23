package com.reservation.repository;

import com.reservation.model.Reservation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FileReservationRepository implements ReservationRepository {
    private final List<Reservation> reservations = new ArrayList<>();
    private final Path filePath = Path.of("data", "reservations.csv");

    @Override
    public void save(Reservation reservation) {
        reservations.add(reservation);
        saveToFile();
    }

    @Override
    public void update(Reservation reservation) {
        saveToFile();
    }

    @Override
    public List<Reservation> findAll() {
        return new ArrayList<>(reservations);
    }

    @Override
    public Optional<Reservation> findByBookingId(String bookingId) {
        for (Reservation reservation : reservations) {
            if (reservation.getBookingId().equalsIgnoreCase(bookingId)) {
                return Optional.of(reservation);
            }
        }
        return Optional.empty();
    }

    private void saveToFile() {
        try {
            Files.createDirectories(filePath.getParent());
            List<String> lines = new ArrayList<>();
            lines.add("BookingId,Type,Name,Age,Gender,Phone,Email,Source,Destination,Date,Seat,Fare,Status,BookingTime");

            for (Reservation reservation : reservations) {
                lines.add(reservation.toFileLine());
            }

            Files.write(filePath, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Could not save reservation file: " + e.getMessage());
        }
    }
}
