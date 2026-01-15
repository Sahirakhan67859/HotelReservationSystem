package com.hotel.domain;

public class HowMany {
    private int number; // The quantity needed
    private RoomType type;

    public HowMany(int number, RoomType type) {
        if (number <= 0) throw new IllegalArgumentException("Quantity must be at least 1.");
        if (type == null) throw new IllegalArgumentException("RoomType cannot be null.");
        
        this.number = number;
        this.type = type;
    }

    public int getNumber() { return number; }
    public RoomType getType() { return type; }
}