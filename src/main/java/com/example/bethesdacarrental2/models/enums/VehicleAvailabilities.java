package com.example.bethesdacarrental2.models.enums;

public enum VehicleAvailabilities {
    RENTED("Rented"),
    AVAILABLE("Available"),
    BEING_SERVICED("Being Serviced");

    private final String displayName;

    VehicleAvailabilities(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
