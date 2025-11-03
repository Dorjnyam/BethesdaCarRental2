package com.example.bethesdacarrental2.models;

import com.example.bethesdacarrental2.models.enums.VehicleAvailabilities;
import com.example.bethesdacarrental2.models.enums.VehicleCategories;
import com.example.bethesdacarrental2.models.enums.VehicleCondition;

import java.io.Serializable;

public class Vehicle implements Serializable {
    private static final long serialVersionUID = 1L;

    public String TagNumber;
    public String Make;
    public String Model;
    public int Doors;
    public int Passengers;
    public VehicleCondition Condition;
    public VehicleCategories Category;
    public VehicleAvailabilities Availability;
    public String ImagePath;

    public Vehicle() {
    }

    public Vehicle(String tagNumber, String make, String model, int doors, int passengers,
                   VehicleCondition condition, VehicleCategories category,
                   VehicleAvailabilities availability, String imagePath) {
        TagNumber = tagNumber;
        Make = make;
        Model = model;
        Doors = doors;
        Passengers = passengers;
        Condition = condition;
        Category = category;
        Availability = availability;
        ImagePath = imagePath;
    }

    public String getTagNumber() { return TagNumber; }
    public void setTagNumber(String tagNumber) { TagNumber = tagNumber; }

    public String getMake() { return Make; }
    public void setMake(String make) { Make = make; }

    public String getModel() { return Model; }
    public void setModel(String model) { Model = model; }

    public int getDoors() { return Doors; }
    public void setDoors(int doors) { Doors = doors; }

    public int getPassengers() { return Passengers; }
    public void setPassengers(int passengers) { Passengers = passengers; }

    public VehicleCondition getCondition() { return Condition; }
    public void setCondition(VehicleCondition condition) { Condition = condition; }

    public VehicleCategories getCategory() { return Category; }
    public void setCategory(VehicleCategories category) { Category = category; }

    public VehicleAvailabilities getAvailability() { return Availability; }
    public void setAvailability(VehicleAvailabilities availability) { Availability = availability; }

    public String getImagePath() { return ImagePath; }
    public void setImagePath(String imagePath) { ImagePath = imagePath; }

    @Override
    public String toString() {
        return "Vehicle{" +
                "TagNumber='" + TagNumber + '\'' +
                ", Make='" + Make + '\'' +
                ", Model='" + Model + '\'' +
                ", Doors=" + Doors +
                ", Passengers=" + Passengers +
                ", Condition=" + Condition +
                ", Category=" + Category +
                ", Availability=" + Availability +
                ", ImagePath='" + ImagePath + '\'' +
                '}';
    }
}
