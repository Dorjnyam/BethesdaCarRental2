package com.example.bethesdacarrental2.models;

import com.example.bethesdacarrental2.models.enums.NewRentalOrderState;
import com.example.bethesdacarrental2.models.enums.NewRentalOrderStatus;
import com.example.bethesdacarrental2.models.enums.NewRentalOrderTankLevel;

import java.io.Serializable;
import java.time.LocalDate;

public class RentalOrders implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int RECEIPT_NUMBER = 100000;

    public Employee Employee;
    public Vehicle Vehicle;
    public String FirstName;
    public String LastName;
    public String Address;
    public NewRentalOrderState State;
    public String ZipCode;
    public Double MileageStart;
    public Double MileageEnd;
    public Double MileageTotal;
    public NewRentalOrderTankLevel Tank;
    public LocalDate DateProcessed;
    public LocalDate RentDateStart;
    public LocalDate RentDateEnd;
    public Integer TotalDate;
    public RentalRates RateApplied;
    public Double SubTotal;
    public Double TaxRate;
    public Double TaxAmount;
    public Double OrderTotal;
    public NewRentalOrderStatus OrderStatus;
    public String Notes;
    private final int Receipt;

    public RentalOrders() {
        Receipt = ++RECEIPT_NUMBER;
    }

    public RentalOrders(Employee employee, Vehicle vehicle, String firstName, String lastName, String address, NewRentalOrderState state, String zipCode, Double mileageStart, Double mileageEnd, Double mileageTotal, NewRentalOrderTankLevel tank, LocalDate dateProcessed, LocalDate rentDateStart, LocalDate rentDateEnd, Integer totalDate, RentalRates rateApplied, Double subTotal, Double taxRate, Double taxAmount, Double orderTotal, NewRentalOrderStatus orderStatus, String notes) {
        Employee = employee;
        Vehicle = vehicle;
        FirstName = firstName;
        LastName = lastName;
        Address = address;
        State = state;
        ZipCode = zipCode;
        MileageStart = mileageStart;
        MileageEnd = mileageEnd;
        MileageTotal = mileageTotal;
        Tank = tank;
        DateProcessed = dateProcessed;
        RentDateStart = rentDateStart;
        RentDateEnd = rentDateEnd;
        TotalDate = totalDate;
        RateApplied = rateApplied;
        SubTotal = subTotal;
        TaxRate = taxRate;
        TaxAmount = taxAmount;
        OrderTotal = orderTotal;
        OrderStatus = orderStatus;
        Notes = notes;
        Receipt = ++RECEIPT_NUMBER;
    }

    public Employee getEmployee() {
        return Employee;
    }

    public void setEmployee(Employee employee) {
        Employee = employee;
    }

    public Vehicle getVehicle() {
        return Vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        Vehicle = vehicle;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public NewRentalOrderState getState() {
        return State;
    }

    public void setState(NewRentalOrderState state) {
        State = state;
    }

    public String getZipCode() {
        return ZipCode;
    }

    public void setZipCode(String zipCode) {
        ZipCode = zipCode;
    }

    public Double getMileageStart() {
        return MileageStart;
    }

    public void setMileageStart(Double mileageStart) {
        MileageStart = mileageStart;
    }

    public Double getMileageEnd() {
        return MileageEnd;
    }

    public void setMileageEnd(Double mileageEnd) {
        MileageEnd = mileageEnd;
    }

    public Double getMileageTotal() {
        return MileageTotal;
    }

    public void setMileageTotal(Double mileageTotal) {
        MileageTotal = mileageTotal;
    }

    public NewRentalOrderTankLevel getTank() {
        return Tank;
    }

    public void setTank(NewRentalOrderTankLevel tank) {
        Tank = tank;
    }

    public LocalDate getDateProcessed() {
        return DateProcessed;
    }

    public void setDateProcessed(LocalDate dateProcessed) {
        DateProcessed = dateProcessed;
    }

    public LocalDate getRentDateStart() {
        return RentDateStart;
    }

    public void setRentDateStart(LocalDate rentDateStart) {
        RentDateStart = rentDateStart;
    }

    public LocalDate getRentDateEnd() {
        return RentDateEnd;
    }

    public void setRentDateEnd(LocalDate rentDateEnd) {
        RentDateEnd = rentDateEnd;
    }

    public Integer getTotalDate() {
        return TotalDate;
    }

    public void setTotalDate(Integer totalDate) {
        TotalDate = totalDate;
    }

    public RentalRates getRateApplied() {
        return RateApplied;
    }

    public void setRateApplied(RentalRates rateApplied) {
        RateApplied = rateApplied;
    }

    public Double getSubTotal() {
        return SubTotal;
    }

    public void setSubTotal(Double subTotal) {
        SubTotal = subTotal;
    }

    public Double getTaxRate() {
        return TaxRate;
    }

    public void setTaxRate(Double taxRate) {
        TaxRate = taxRate;
    }

    public Double getTaxAmount() {
        return TaxAmount;
    }

    public void setTaxAmount(Double taxAmount) {
        TaxAmount = taxAmount;
    }

    public Double getOrderTotal() {
        return OrderTotal;
    }

    public void setOrderTotal(Double orderTotal) {
        OrderTotal = orderTotal;
    }

    public NewRentalOrderStatus getOrderStatus() {
        return OrderStatus;
    }

    public void setOrderStatus(NewRentalOrderStatus orderStatus) {
        OrderStatus = orderStatus;
    }

    public String getNotes() {
        return Notes;
    }

    public void setNotes(String notes) {
        Notes = notes;
    }

    public int getReceipt() {
        return Receipt;
    }

    @Override
    public String toString() {
        return "RentalOrders{" +
                "Employee=" + Employee +
                ", Vehicle=" + Vehicle +
                ", FirstName='" + FirstName + '\'' +
                ", LastName='" + LastName + '\'' +
                ", Address='" + Address + '\'' +
                ", State=" + State +
                ", ZipCode='" + ZipCode + '\'' +
                ", MileageStart=" + MileageStart +
                ", MileageEnd=" + MileageEnd +
                ", MileageTotal=" + MileageTotal +
                ", Tank=" + Tank +
                ", DateProcessed=" + DateProcessed +
                ", RentDateStart=" + RentDateStart +
                ", RentDateEnd=" + RentDateEnd +
                ", TotalDate=" + TotalDate +
                ", RateApplied=" + RateApplied +
                ", SubTotal=" + SubTotal +
                ", TaxRate=" + TaxRate +
                ", TaxAmount=" + TaxAmount +
                ", OrderTotal=" + OrderTotal +
                ", OrderStatus=" + OrderStatus +
                ", Notes='" + Notes + '\'' +
                ", Receipt=" + Receipt +
                '}';
    }
}
