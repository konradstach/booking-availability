package com.example.bookingavailability.booking;

import java.time.LocalDateTime;
import java.util.List;

public class ParkingSportAvailabilityChecker {

    public boolean isParkingSpotAvailable(List<Booking> existingBookingsForParkingSpot, LocalDateTime requestedStart, LocalDateTime requestedEnd) {
        return false;
        // TODO
        // The method should return:
        // true if requested time range does not overlap any existing booking
        // false otherwise
    }
}