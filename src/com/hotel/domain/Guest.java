package com.hotel.domain;

public class Guest {
    private String name;
    private String addressDetails;

    public Guest(String name, String addressDetails) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Guest name cannot be empty.");
        if (addressDetails == null || addressDetails.isBlank()) throw new IllegalArgumentException("Address cannot be empty.");
        
        this.name = name;
        this.addressDetails = addressDetails;
    }

    public String getName() { return name; }
}