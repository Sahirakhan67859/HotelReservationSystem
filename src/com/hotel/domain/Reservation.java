package com.hotel.domain;

import java.time.LocalDate;

public class Reservation {
    private LocalDate reservationDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private int number; // Confirmation number
    private Room room;
    private Guest occupant;
    private ReserverPayer payer;

    public Reservation(LocalDate startDate, LocalDate endDate, Room room, Guest occupant, ReserverPayer payer) {
        if (startDate == null || endDate == null) throw new IllegalArgumentException("Dates cannot be null.");
        if (endDate.isBefore(startDate)) throw new IllegalArgumentException("End date cannot be before start date.");
        if (room == null || occupant == null || payer == null) throw new IllegalArgumentException("Reservation details cannot be null.");

        this.reservationDate = LocalDate.now();
        this.startDate = startDate;
        this.endDate = endDate;
        this.room = room;
        this.occupant = occupant;
        this.payer = payer;
        
        // Generate a simple random ID for the reservation number
        this.number = (int)(Math.random() * 10000);
        
        // Mark room as occupied
        this.room.setOccupied(true);
    }
    
    public Room getRoom() { return room; }
    public int getNumber() { return number; }

    @Override
    public String toString() {
        return "Reservation [ID=" + number + ", Room=" + room.getNumber() + ", Guest=" + occupant.getName() + "]";
    }
}