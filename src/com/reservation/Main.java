package com.reservation;

import com.reservation.repository.FileReservationRepository;
import com.reservation.repository.ReservationRepository;
import com.reservation.service.ReservationService;
import com.reservation.ui.BookingFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ReservationRepository repository = new FileReservationRepository();
            ReservationService service = new ReservationService(repository);
            BookingFrame frame = new BookingFrame(service);
            frame.setVisible(true);
        });
    }
}
