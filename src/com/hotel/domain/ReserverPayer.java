package com.hotel.domain;

public class ReserverPayer {
    private String id; // Represents Identity
    private String creditCardDetails;

    public ReserverPayer(String id, String creditCardDetails) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID cannot be empty.");
        if (creditCardDetails == null || creditCardDetails.isBlank()) throw new IllegalArgumentException("Credit Card details cannot be empty.");
        
        this.id = id;
        this.creditCardDetails = creditCardDetails;
    }

    // Getters
    public String getId() { return id; }
    public String getCreditCardDetails() { return creditCardDetails; }
}