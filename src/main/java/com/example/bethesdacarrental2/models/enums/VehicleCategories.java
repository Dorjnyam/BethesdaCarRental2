package com.example.bethesdacarrental2.models.enums;

public enum VehicleCategories {
    SUV("SUV"),
    TRUCK("Truck"),
    FULL_SIZE("Full Size"),
    MINI_VAN("Mini Van"),
    COMPACT("Compact"),
    STANDARD("Standard"),
    ECONOMY("Economy"),
    PASSENGER_VAN("Passenger Van");
    private final String displayName;

    VehicleCategories(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
