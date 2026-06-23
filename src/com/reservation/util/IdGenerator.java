package com.reservation.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class IdGenerator {
    private static final Random RANDOM = new Random();

    private IdGenerator() {
    }

    public static String createBookingId() {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        int number = 100 + RANDOM.nextInt(900);
        return "ORS" + time + number;
    }
}
