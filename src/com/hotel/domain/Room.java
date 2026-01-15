package com.hotel.domain;

public class Room {
    private int number;
    private RoomType roomType;
    private boolean isOccupied; // Tracks 'occupied' status from UML

    public Room(int number, RoomType roomType) {
        if (number <= 0) throw new IllegalArgumentException("Room number must be positive.");
        if (roomType == null) throw new IllegalArgumentException("RoomType cannot be null.");
        
        this.number = number;
        this.roomType = roomType;
        this.isOccupied = false;
    }

    public int getNumber() { return number; }
    public RoomType getRoomType() { return roomType; }
    
    public boolean isOccupied() { return isOccupied; }
    
    public void setOccupied(boolean occupied) {
        this.isOccupied = occupied;
    }
}