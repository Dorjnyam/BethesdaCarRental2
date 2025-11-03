package com.example.bethesdacarrental2.models.enums;

public enum VehicleCondition {
    GOOD("Good"),
    OTHER("Other"),
    EXCELLENT("Excellent"),
    DRIVEABLE("Driveable"),
    NEEDS_REPAIR("Needs Repair");

    private final String displayName;

    VehicleCondition(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
