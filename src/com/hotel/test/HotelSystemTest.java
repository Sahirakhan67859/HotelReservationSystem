package com.hotel.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import com.hotel.domain.*;

class HotelSystemTest {

    private HotelChain chain;
    private Hotel hotel;
    private RoomType singleRoom;
    private Guest guest;
    private ReserverPayer payer;

    // AAA Style: Arrange (Setup)
    @BeforeEach
    void setUp() {
        chain = new HotelChain("Sahira Hotels");
        hotel = new Hotel("Sahira Downtown");
        singleRoom = new RoomType("Single", 100.0);
        
        // Add 2 rooms to hotel
        hotel.addRoom(new Room(101, singleRoom));
        hotel.addRoom(new Room(102, singleRoom));
        
        chain.addHotel(hotel);
        
        guest = new Guest("Sahira", "Karachi, Pakistan");
        payer = new ReserverPayer("ID123", "4242-4242-4242");
    }

    @Test
    void testMakeReservationSuccess() {
        // Act
        Reservation res = chain.makeReservation(hotel, LocalDate.now(), LocalDate.now().plusDays(2), singleRoom, guest, payer);
        
        // Assert
        assertNotNull(res);
        assertTrue(res.getRoom().isOccupied());
    }

    @Test
    void testAvailabilityCheck() {
        // Act & Assert
        assertTrue(hotel.isAvailable(singleRoom));
    }

    @Test
    void testRoomOccupancyDefensive() {
        // Arrange: Book all rooms (only 2 available)
        chain.makeReservation(hotel, LocalDate.now(), LocalDate.now().plusDays(1), singleRoom, guest, payer);
        chain.makeReservation(hotel, LocalDate.now(), LocalDate.now().plusDays(1), singleRoom, guest, payer);

        // Act & Assert: Try to book a 3rd room, should fail
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            chain.makeReservation(hotel, LocalDate.now(), LocalDate.now().plusDays(1), singleRoom, guest, payer);
        });
        
        assertEquals("Room not available.", exception.getMessage());
    }
    
    @Test
    void testInvalidGuestInput() {
        // Assert Defensive Programming
        assertThrows(IllegalArgumentException.class, () -> {
            new Guest("", "Address");
        });
    }
}