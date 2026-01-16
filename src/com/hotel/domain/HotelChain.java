package com.hotel.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelChain {
    private String name;
    private List<Hotel> hotels;
    private List<Reservation> reservations;

    public HotelChain(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Chain name cannot be empty.");
        this.name = name;
        this.hotels = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public void addHotel(Hotel hotel) {
        if (hotel == null) throw new IllegalArgumentException("Hotel cannot be null.");
        this.hotels.add(hotel);
    }

    // Corresponds to UML: +makeReservation()
    public Reservation makeReservation(Hotel hotel, LocalDate start, LocalDate end, RoomType type, Guest guest, ReserverPayer payer) {
        // Defensive check: Ensure hotel belongs to this chain
        if (!hotels.contains(hotel)) {
            throw new IllegalArgumentException("Hotel does not belong to this chain.");
        }

        if (hotel.isAvailable(type)) {
            Reservation res = hotel.createReservation(start, end, type, guest, payer);
            reservations.add(res);
            System.out.println("Reservation created successfully: " + res.getNumber());
            return res;
        } else {
            throw new IllegalStateException("Room not available.");
        }
    }

    // Corresponds to UML: +cancelReservation()
    public void cancelReservation(int reservationNumber) {
        Reservation toCancel = null;
        for (Reservation r : reservations) {
            if (r.getNumber() == reservationNumber) {
                toCancel = r;
                break;
            }
        }
        
        if (toCancel != null) {
            toCancel.getRoom().setOccupied(false); // Free up the room
            reservations.remove(toCancel);
            System.out.println("Reservation " + reservationNumber + " cancelled.");
        } else {
            System.out.println("Reservation not found.");
        }
    }
}