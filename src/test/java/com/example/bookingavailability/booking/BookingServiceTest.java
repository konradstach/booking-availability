package com.example.bookingavailability.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {

    private final ParkingSportAvailabilityChecker service = new ParkingSportAvailabilityChecker();

    private static LocalDateTime time(int hour) {
        return LocalDateTime.of(2025, 1, 1, hour, 0);
    }

    @Test
    void shouldReturnTrueWhenNoBookingsExist() {

        boolean available = service.isParkingSpotAvailable(
                List.of(),
                time(10),
                time(11)
        );

        assertTrue(available);
    }

    @Test
    void shouldReturnFalseWhenBookingOverlapsInsideExistingBooking() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(10), time(12))
                ),
                time(11),
                time(11).plusMinutes(30)
        );

        assertFalse(available);
    }

    @Test
    void shouldReturnFalseWhenBookingStartsBeforeAndEndsInsideExistingBooking() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(10), time(12))
                ),
                time(9),
                time(11)
        );

        assertFalse(available);
    }

    @Test
    void shouldReturnFalseWhenBookingStartsInsideAndEndsAfterExistingBooking() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(10), time(12))
                ),
                time(11),
                time(13)
        );

        assertFalse(available);
    }

    @Test
    void shouldReturnFalseWhenBookingFullyCoversExistingBooking() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(10), time(12))
                ),
                time(9),
                time(13)
        );

        assertFalse(available);
    }

    @Test
    void shouldAllowBookingImmediatelyAfterExistingBooking() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(10), time(12))
                ),
                time(12),
                time(13)
        );

        assertTrue(available);
    }

    @Test
    void shouldAllowBookingImmediatelyBeforeExistingBooking() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(10), time(12))
                ),
                time(8),
                time(10)
        );

        assertTrue(available);
    }

    @Test
    void shouldDetectOverlapAcrossMultipleBookings() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(8), time(9)),
                        new Booking(time(10), time(12)),
                        new Booking(time(14), time(15))
                ),
                time(11),
                time(13)
        );

        assertFalse(available);
    }

    @Test
    void shouldReturnTrueWhenBetweenBookings() {

        boolean available = service.isParkingSpotAvailable(
                List.of(
                        new Booking(time(8), time(9)),
                        new Booking(time(10), time(12)),
                        new Booking(time(14), time(15))
                ),
                time(12),
                time(14)
        );

        assertTrue(available);
    }

    @Test
    void shouldThrowWhenRequestedStartEqualsEnd() {

        assertThrows(
                Exception.class,
                () -> service.isParkingSpotAvailable(
                        List.of(),
                        time(10),
                        time(10)
                )
        );
    }

    @Test
    void shouldThrowWhenRequestedStartAfterEnd() {

        assertThrows(
                Exception.class,
                () -> service.isParkingSpotAvailable(
                        List.of(),
                        time(12),
                        time(10)
                )
        );
    }

    @Test
    void shouldThrowWhenExistingBookingIsInvalid() {

        assertThrows(
                Exception.class,
                () -> service.isParkingSpotAvailable(
                        List.of(
                                new Booking(time(12), time(10))
                        ),
                        time(14),
                        time(15)
                )
        );
    }

    @Test
    void shouldThrowWhenRequestedStartIsNull() {

        assertThrows(
                Exception.class,
                () -> service.isParkingSpotAvailable(
                        List.of(),
                        null,
                        time(11)
                )
        );
    }

    @Test
    void shouldThrowWhenRequestedEndIsNull() {

        assertThrows(
                Exception.class,
                () -> service.isParkingSpotAvailable(
                        List.of(),
                        time(10),
                        null
                )
        );
    }
}