package com.example.bethesdacarrental2.models.enums;

public enum NewRentalOrderTankLevel {
    EMPTY("Empty"),
    ONE_FOURTH_EMPTY("1/4 Empty"),
    HALF_TANK("Half Tank"),
    TREE_FOURTH_EMPTY("3/4 Full"),
    FULL("Full");
    private final String displayName;

    NewRentalOrderTankLevel(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
