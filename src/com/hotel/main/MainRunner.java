package com.hotel.main;

import java.time.LocalDate;
import com.hotel.domain.*;

public class MainRunner {

    public static void main(String[] args) {
        System.out.println("=== Hotel Reservation System Startup ===");

        // 1. Initialize Hotel Chain
        HotelChain myChain = new HotelChain("Iqra International Chain");

        // 2. Create Hotels and Room Types
        Hotel hotelKarachi = new Hotel("Iqra Karachi View");
        RoomType deluxe = new RoomType("Deluxe", 200.0);
        RoomType standard = new RoomType("Standard", 100.0);

        // 3. Add Rooms to Hotel
        hotelKarachi.addRoom(new Room(101, deluxe));
        hotelKarachi.addRoom(new Room(102, standard));
        hotelKarachi.addRoom(new Room(103, standard)); // Two standard rooms

        // 4. Add Hotel to Chain
        myChain.addHotel(hotelKarachi);
        System.out.println("Initialized Hotel: " + hotelKarachi.getName());

        // 5. Create Actors (Guest and Payer)
        Guest guest1 = new Guest("Sahira", "Gulshan-e-Iqbal");
        ReserverPayer payer1 = new ReserverPayer("CNIC-999", "VISA-1234");

        // ==========================================
        // Use Case 1: Checking Availability
        // ==========================================
        System.out.println("\n--- Checking Availability ---");
        boolean isStandardAvailable = hotelKarachi.isAvailable(standard);
        System.out.println("Standard Room Available? " + isStandardAvailable);

        // ==========================================
        // Use Case 2: Making a Reservation
        // ==========================================
        System.out.println("\n--- Making Reservation ---");
        try {
            Reservation res1 = myChain.makeReservation(
                hotelKarachi, 
                LocalDate.of(2025, 11, 3), 
                LocalDate.of(2025, 11, 10), 
                standard, 
                guest1, 
                payer1
            );
            System.out.println("Reservation Confirmed for Room: " + res1.getRoom().getNumber());
        } catch (Exception e) {
            System.err.println("Booking Failed: " + e.getMessage());
        }

        // ==========================================
        // Use Case 3: Defensive Programming (Error Handling)
        // ==========================================
        System.out.println("\n--- Testing Defensive Logic (Booking full hotel) ---");
        try {
            // Book the remaining standard room
            myChain.makeReservation(hotelKarachi, LocalDate.now(), LocalDate.now(), standard, guest1, payer1);
            // Try to book a 3rd standard room (Should fail)
            System.out.println("Attempting to book unavailable room...");
            myChain.makeReservation(hotelKarachi, LocalDate.now(), LocalDate.now(), standard, guest1, payer1);
        } catch (Exception e) {
            System.out.println("Expected Error Caught: " + e.getMessage());
        }
        
        System.out.println("\n=== System Execution Finished ===");
    }
}