package com.hotel.domain;

public class RoomType {
    private String kind;
    private double cost;

    public RoomType(String kind, double cost) {
        if (kind == null || kind.isBlank()) throw new IllegalArgumentException("Room kind cannot be empty.");
        if (cost < 0) throw new IllegalArgumentException("Cost cannot be negative.");
        
        this.kind = kind;
        this.cost = cost;
    }

    public String getKind() { return kind; }
    public double getCost() { return cost; }
}