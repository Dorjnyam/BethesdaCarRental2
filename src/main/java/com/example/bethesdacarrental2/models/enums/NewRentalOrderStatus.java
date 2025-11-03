package com.example.bethesdacarrental2.models.enums;

public enum NewRentalOrderStatus {
    ORDER_RESERVED("Order Reserved"),
    VEHICLE_WITH_CUSTOMER("Vehicle With Customer"),
    RENTAL_ORDER_COMPLETED("Rental Order Completed");
    private final String displayName;

    NewRentalOrderStatus(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
