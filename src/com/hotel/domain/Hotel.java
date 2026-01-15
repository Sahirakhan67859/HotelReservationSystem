package com.hotel.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String name;
    private List<Room> rooms;

    public Hotel(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Hotel name cannot be empty.");
        this.name = name;
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        if (room == null) throw new IllegalArgumentException("Cannot add null room.");
        this.rooms.add(room);
    }

    // Corresponds to UML: +available()
    public boolean isAvailable(RoomType type) {
        for (Room r : rooms) {
            if (r.getRoomType().getKind().equals(type.getKind()) && !r.isOccupied()) {
                return true;
            }
        }
        return false;
    }

    // Corresponds to UML: +createReservation()
    public Reservation createReservation(LocalDate start, LocalDate end, RoomType type, Guest guest, ReserverPayer payer) {
        for (Room r : rooms) {
            if (r.getRoomType().getKind().equals(type.getKind()) && !r.isOccupied()) {
                return new Reservation(start, end, r, guest, payer);
            }
        }
        throw new IllegalStateException("No available rooms of type: " + type.getKind());
    }
    
    public String getName() { return name; }
}