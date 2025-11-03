package com.example.bethesdacarrental2.models;

public class RentalRates {
    String Category;
    Double Daily, Weekly, Monthly, Weekend;

    public RentalRates(String category, Double daily, Double weekly, Double monthly, Double weekend) {
        Category = category;
        Daily = daily;
        Weekly = weekly;
        Monthly = monthly;
        Weekend = weekend;
    }

    public String getCategory() {
        return Category;
    }

    public Double getDaily() {
        return Daily;
    }

    public Double getWeekly() {
        return Weekly;
    }

    public Double getMonthly() {
        return Monthly;
    }

    public Double getWeekend() {
        return Weekend;
    }
}
