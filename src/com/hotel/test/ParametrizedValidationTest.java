package com.hotel.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import com.hotel.domain.Guest;
import com.hotel.domain.RoomType;

class ParametrizedValidationTest {

    /**
     * Test Case 1: Validate Guest Name Inputs
     * Uses @NullAndEmptySource to automatically test 'null' and '""'
     * Uses @ValueSource to test strings that are just whitespace
     */
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t", "\n"})
    void testGuestNameValidation(String invalidName) {
        // AAA Style: Arrange & Act (inside assert) & Assert
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Guest(invalidName, "Valid Address");
        });
        
        // Optional: Verify the error message is what we expect
        assertEquals("Guest name cannot be empty.", exception.getMessage());
    }

    /**
     * Test Case 2: Validate Room Costs
     * Uses @ValueSource to pass multiple negative double values
     */
    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -10.5, -0.01})
    void testRoomTypeCostValidation(double invalidCost) {
        // AAA Style: Arrange & Act (inside assert) & Assert
        
        assertThrows(IllegalArgumentException.class, () -> {
            new RoomType("Deluxe", invalidCost);
        });
    }
}