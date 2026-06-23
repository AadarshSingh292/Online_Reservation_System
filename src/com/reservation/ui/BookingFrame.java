package com.reservation.ui;

import com.reservation.exception.InvalidBookingException;
import com.reservation.model.Reservation;
import com.reservation.model.ReservationType;
import com.reservation.model.SeatPreference;
import com.reservation.service.ReservationService;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BookingFrame extends JFrame {
    private final ReservationService reservationService;

    private final JTextField nameField = new JTextField();
    private final JTextField ageField = new JTextField();
    private final JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
    private final JTextField phoneField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField sourceField = new JTextField();
    private final JTextField destinationField = new JTextField();
    private final JTextField dateField = new JTextField("2026-07-10");
    private final JComboBox<ReservationType> typeBox = new JComboBox<>(ReservationType.values());
    private final JComboBox<SeatPreference> seatBox = new JComboBox<>(SeatPreference.values());
    private final JTextField cancelField = new JTextField();
    private final JTextArea outputArea = new JTextArea();

    public BookingFrame(ReservationService reservationService) {
        this.reservationService = reservationService;
        setupFrame();
        addComponents();
    }

    private void setupFrame() {
        setTitle("Oline Reservation System");
        setSize(780, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(161, 175, 220));
    }

    private void addComponents() {
        JLabel titleLabel = new JLabel("Online Reservation System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(7, 62, 122));
        add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(12, 2, 8, 8));
        formPanel.setBackground(new Color(149, 182, 173));

        formPanel.add(new JLabel( "FULL NAME"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("AGE"));
        formPanel.add(ageField);
        formPanel.add(new JLabel( "GENDER"));
        formPanel.add(genderBox);
        formPanel.add(new JLabel( "PHONE NUMBER"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel( "EMAIL ID :"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("FROM"));
        formPanel.add(sourceField);
        formPanel.add(new JLabel("TO"));
        formPanel.add(destinationField);
        formPanel.add(new JLabel("JOURNEY DATE (YYYY-MM-DD)"));
        formPanel.add(dateField);
        formPanel.add(new JLabel("RESERVATION TYPE"));
        formPanel.add(typeBox);
        formPanel.add(new JLabel("SEAT PREFERENCE"));
        formPanel.add(seatBox);

        JButton bookButton = new JButton("BOOK RESERVATION");
        JButton clearButton = new JButton("CLEAR");
        formPanel.add(bookButton);
        formPanel.add(clearButton);

        formPanel.add(new JLabel( "CANCEL BY BOOKING ID"));
        formPanel.add(cancelField);

        add(formPanel, BorderLayout.WEST);

        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setText("Booked reservations will appear here.\n");
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(238, 242, 255));

        JButton showButton = new JButton("Show All Bookings");
        JButton cancelButton = new JButton("Cancel Booking");
        bottomPanel.add(showButton);
        bottomPanel.add(cancelButton);
        add(bottomPanel, BorderLayout.SOUTH);

        bookButton.addActionListener(event -> bookReservation());
        clearButton.addActionListener(event -> clearFields());
        showButton.addActionListener(event -> showAllReservations());
        cancelButton.addActionListener(event -> cancelReservation());
        typeBox.addActionListener(event -> updateSeatOptions());

        updateSeatOptions();
    }

    private void updateSeatOptions() {
        seatBox.removeAllItems();
        ReservationType selectedType = (ReservationType) typeBox.getSelectedItem();

        if (selectedType == ReservationType.TRAIN) {
            seatBox.addItem(SeatPreference.LOWER);
            seatBox.addItem(SeatPreference.MIDDLE);
            seatBox.addItem(SeatPreference.UPPER);
        } else {
            seatBox.addItem(SeatPreference.WINDOW);
            seatBox.addItem(SeatPreference.AISLE);
            seatBox.addItem(SeatPreference.MIDDLE);
        }
    }


    private void bookReservation() {
        try {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = String.valueOf(genderBox.getSelectedItem());
            String phone = phoneField.getText();
            String email = emailField.getText();
            String source = sourceField.getText();
            String destination = destinationField.getText();
            LocalDate journeyDate = LocalDate.parse(dateField.getText());
            ReservationType type = (ReservationType) typeBox.getSelectedItem();
            SeatPreference seatPreference = (SeatPreference) seatBox.getSelectedItem();

            Reservation reservation = reservationService.bookReservation(name, age, gender, phone, email,
                    source, destination, journeyDate, type, seatPreference);

            JOptionPane.showMessageDialog(this, "Booking successful!\nBooking ID: " + reservation.getBookingId());
            outputArea.append("\n" + reservation.getShortDetails());
            clearFields();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Date format should be YYYY-MM-DD.");
        } catch (InvalidBookingException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void showAllReservations() {
        outputArea.setText("");

        if (reservationService.getAllReservations().isEmpty()) {
            outputArea.setText("No reservations are booked yet.");
            return;
        }

        for (Reservation reservation : reservationService.getAllReservations()) {
            outputArea.append(reservation.getShortDetails() + "\n");
        }
    }

    private void cancelReservation() {
        try {
            String bookingId = cancelField.getText();
            reservationService.cancelReservation(bookingId);
            JOptionPane.showMessageDialog(this, "Reservation cancelled.");
            showAllReservations();
        } catch (InvalidBookingException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void clearFields() {
        nameField.setText("");
        ageField.setText("");
        phoneField.setText("");
        emailField.setText("");
        sourceField.setText("");
        destinationField.setText("");
        dateField.setText("");
    }
}
