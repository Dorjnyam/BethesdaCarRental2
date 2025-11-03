package com.example.bethesdacarrental2.models.enums;

public enum NewRentalOrderCondition {
    BAD("Bad"),
    GOOD("Good"),
    OTHER("Other"),
    EXCELLENT("Excellent"),
    DRIVEABLE("Driveable"),
    NEEDS_REPAIR("Needs Repair");
    private final String displayName;

    NewRentalOrderCondition(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
