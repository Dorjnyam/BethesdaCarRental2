package com.example.bethesdacarrental2.models;

import java.io.Serial;
import java.io.Serializable;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    public String EmployeeNumber;
    public String FirstName;
    public String LastName;
    public String Title;

    public Employee() {
    }

    public Employee(String employeeNumber, String firstName, String lastName, String title) {
        EmployeeNumber = employeeNumber;
        FirstName = firstName;
        LastName = lastName;
        Title = title;
    }

    public String getEmployeeNumber() {
        return EmployeeNumber;
    }

    public String getFirstName() {
        return FirstName;
    }

    public String getLastName() {
        return LastName;
    }

    public String getTitle() {
        return Title;
    }

    public void setEmployeeNumber(String employeeNumber) {
        EmployeeNumber = employeeNumber;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public void setTitle(String title) {
        Title = title;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "EmployeeNumber='" + EmployeeNumber + '\'' +
                ", FirstName='" + FirstName + '\'' +
                ", LastName='" + LastName + '\'' +
                ", Title='" + Title + '\'' +
                '}';
    }
}
