package com.example.bookingavailability.booking;

import java.time.LocalDateTime;

public record Booking(
        LocalDateTime start,
        LocalDateTime end
) {
}